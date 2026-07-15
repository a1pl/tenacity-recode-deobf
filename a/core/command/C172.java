package a.core.command;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C172 extends C256 {
   private static int f984;
   private transient int f985;
   private static String f986 = ByteBuffer.wrap(m897()).asCharBuffer().toString();
   private static String[] f987 = new String[17];

   public C172() {
      int var9 = 1772479634;
      String[] var6 = new String[0];
      super("name", "copies your name to the clipboard", ".name", var6);

      label24:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 59164769:
               continue;
            case 142919334:
            default:
               throw new IllegalAccessException();
            case 212927359:
            case 1042537044:
               var9 = 1431347576;
               this.f985 = 846298524 ^ f984;
         }

         while (true) {
            switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
               case 61892381:
               default:
                  throw new IllegalAccessException();
               case 88894856:
                  var9 = 1170163760;
                  break label24;
               case 1086795421:
                  break;
               case 1197507479:
                  break label24;
            }
         }
      }

      int var10000 = 1452256361 ^ var9;
   }

   @Override
   public void execute(String[] var1) {
      int var10 = 42466649;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 339733192) {
         var10 = 1055062131;
         C250.copy(this.mc.thePlayer.getName());
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -149437543) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -149437543) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 179022456);

            throw new IOException("double");
         }

         var10 = 714954932;
         String var3 = sobrpxeopa(m896(), var10);
         this.sendChatWithInfo(var3);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1424672161) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1424672161) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (709146269 ^ var10)) {
            int var10000 = 538306830 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 339733192 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (932295973 ^ var10)) {
               var10000 = 118454531 ^ var10;
               throw new IOException();
            }
         }
      }
   }

   static {
      f987[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f987[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f987[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f987[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f987[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f987[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f987[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f987[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f987[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f987[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f987[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f987[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f987[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f987[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f987[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f987[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f987[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(-6416539627701826374L).nextInt();
      f984 = -1867736206 ^ var3;
   }

   public static String sobrpxeopa(byte[] var0, int var1) {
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
      String var29 = f986;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var91 = StandardCharsets.UTF_16BE;
            return new String(var11, var91);
         }

         byte var85 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var90 = var8[var92];
         byte var87 = (byte)(var85 ^ var90);
         var11[var12] = var87;
         var12++;
      }
   }

   private static byte[] m896() {
      return new byte[]{0, 0, 0, 33, 0, 0, 0, 0};
   }

   private static byte[] m897() {
      return new byte[]{
         55,
         114,
         52,
         86,
         53,
         68,
         57,
         90,
         50,
         82,
         49,
         80,
         57,
         21,
         52,
         64,
         51,
         93,
         55,
         68,
         52,
         75,
         53,
         20,
         57,
         93,
         50,
         86,
         49,
         89,
         57,
         80,
         52,
         25,
         51,
         70,
         55,
         94,
         52,
         25,
         53,
         64,
         57,
         91,
         50,
         82,
         49,
         20,
         57,
         86,
         52,
         85,
         51,
         91,
         55,
         65,
         52,
         91,
         53,
         91,
         57,
         82,
         50,
         69,
         49,
         80
      };
   }
}
