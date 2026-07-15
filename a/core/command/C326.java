package a.core.command;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C326 extends C256 {
   private static int f1967;
   private transient int f1968;
   private static String[] f1969 = new String[13];

   public C326() {
      String[] var6 = new String[0];
      super("clearconfig", "Turns off all enabled modules", ".clearconfig", var6);
      int var9 = 689914325;
      this.f1968 = 1072689576 ^ f1967;

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var9)) {
            case 262973075:
               var9 = 1751754861;
            case 1372347459:
               int var10000 = 1324504609 ^ var9;
               return;
            case 1390479688:
            default:
               throw new RuntimeException();
            case 1661501952:
         }
      }
   }

   @Override
   public void execute(String[] var1) {
      int var11 = 2333927;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) == 18671416) {
         var11 = 634564500;
         Stream var6 = C359.INSTANCE.getModuleCollection().getModules().stream();
         Predicate var3 = C72::isEnabled;
         Stream var7 = var6.filter(var3);
         Consumer var8 = C72::toggle;
         var7.forEach(var8);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 781548705) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != -467605997) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 963106962
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 781548705
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 347058596
            );

            throw new RuntimeException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 18671416) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var11) != 874803686);

         throw new RuntimeException("double");
      }
   }

   static {
      f1969[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1969[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f1969[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f1969[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f1969[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f1969[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f1969[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f1969[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f1969[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f1969[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f1969[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f1969[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f1969[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var3 = new Random(6522185418504708684L).nextInt();
      f1967 = -1894097845 ^ var3;
   }

   public static String klosctblra(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2019() {
      return new byte[]{3, 34};
   }
}
