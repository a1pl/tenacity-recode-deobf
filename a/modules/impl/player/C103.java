package a.modules.impl.player;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C103 extends C72 {
   private final C60 f587;
   private static int f588;
   private transient int f589;
   private static String[] f590 = new String[13];

   @Override
   public void onMotionEvent(C108 var1) {
      int var10 = 1762095410;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1211861395) {
         var10 = 740565320;
         float var7 = this.f587.getValue().floatValue();
         byte var4 = 0;
         C240.request(this, var7, var4);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1629555265) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -969892408) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (938801625 ^ var10)) {
            int var10000 = 82062629 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1629555265 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1840529362 ^ var10)) {
               var10000 = 1495070642 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1211861395 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (1936678589 ^ var10)) {
                  var10000 = 973053976 ^ var10;
                  throw new IOException();
               }
            }
         }
      }
   }

   @Override
   public void onDisable() {
      int var5 = 800412999;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 2108336697) {
         var5 = 1417709943;
         C240.release(this);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1543222342) {
            var5 = 1801410806;
            super.onDisable();
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1526384563) {
               return;
            }

            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1526384563) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1520443940);

            throw new IllegalAccessException("double");
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1543222342) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (190239296 ^ var5)) {
            int var10000 = 326983973 ^ var5;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 874499410 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (413172865 ^ var5)) {
               var10000 = 778192730 ^ var5;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 2108336697 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == (1676785698 ^ var5)) {
                  var10000 = 12207884 ^ var5;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public C103() {
      int var24 = 1468411907;
      C16 var3 = C16.PLAYER;
      super("Timer", var3, "changes game speed");
      m427(var24, 1056334385);
      this.f589 = 322387516 ^ f588;
      C60 var15 = new C60("Amount", 1.0, 10.0, 0.1, 0.1);
      this.f587 = var15;
      C41[] var17 = new C41[1];
      C60 var21 = this.f587;
      var17[0] = var21;
      this.addSettings(var17);
   }

   static {
      f590[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f590[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f590[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f590[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f590[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f590[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f590[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f590[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f590[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f590[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f590[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f590[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f590[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(8057016287632102989L).nextInt();
      f588 = 58186247 ^ var3;
   }

   public static String ucomskktzk(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m426() {
      return new byte[]{
         4,
         24,
         107,
         88,
         117,
         43,
         108,
         38,
         71,
         41,
         63,
         3,
         36,
         46,
         86,
         119,
         85,
         70,
         107,
         42,
         118,
         53,
         2,
         45,
         123,
         79,
         111,
         117,
         13,
         127,
         127,
         119,
         41,
         107,
         22,
         40,
         10
      };
   }

   private static int m427(int var0, int var1) {
      return var0 ^ var1;
   }
}
