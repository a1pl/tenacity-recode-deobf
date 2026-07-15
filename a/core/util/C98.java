package a.core.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C98 {
   private ArrayList<C355> f566;
   private static int f567;
   private transient int f568;
   private static String f569 = ByteBuffer.wrap(m415()).asCharBuffer().toString();
   private static String[] f570 = new String[17];

   public C98() {
      int var15 = 959660170;
      this.f568 = 269148581 ^ f567;
      var15 = m416(var15, 1874951887);
      var15 = 1265818056 ^ var15;
      ArrayList var2 = new ArrayList();
      this.f566 = var2;
      var15 = 1542195904 ^ var15;
      C355[] var8 = new C355[3];
      C23 var4 = new C23();
      var8[0] = var4;
      C173 var11 = new C173();
      var8[1] = var11;
      C281 var12 = new C281();
      var8[2] = var12;
      this.addDetections(var8);
      int var10000 = 893600249 ^ var15;
   }

   public void addDetections(C355... var1) {
      int var9 = 591971374;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 440803697) {
         var9 = 1654727829;
         ArrayList var4 = this.f566;
         List var6 = Arrays.asList(var1);
         var4.addAll(var6);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 352920747) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) != 352920747) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1717462757 ^ var9)) {
            int var10000 = 1021385045 ^ var9;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 440803697 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1912192776 ^ var9)) {
               var10000 = 1448058584 ^ var9;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == 392221907 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var9) == (1241215797 ^ var9)) {
                  var10000 = 740051996 ^ var9;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public ArrayList<C355> getDetections() {
      int var5 = 1009956503;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -510282567) {
         return this.f566;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1805660785) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1530628649
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -510282567
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 629009298
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f570[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
      f570[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
      f570[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
      f570[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
      f570[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
      f570[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
      f570[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
      f570[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
      f570[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
      f570[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
      f570[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
      f570[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
      f570[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
      f570[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
      f570[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
      f570[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
      f570[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
      int var3 = new Random(2095585816530325146L).nextInt();
      f567 = 1266169404 ^ var3;
   }

   public static String qsotfpilwj(byte[] var0, int var1) {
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
      String var29 = f569;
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

   private static byte[] m415() {
      return new byte[0];
   }

   private static int m416(int var0, int var1) {
      return var0 ^ var1;
   }
}
