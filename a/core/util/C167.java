package a.core.util;

import com.viaversion.viaversion.api.platform.PlatformTask;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.Future;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C167 implements PlatformTask<Future<?>> {
   private final Future<?> f956;
   private static int f957;
   private transient int f958;
   private static byte[] f959 = m882();
   private static String[] f960 = new String[15];

   public C167(Future<?> var1) {
      int var7 = 1309938535;
      super();
      m883(var7, 1422172766);
      var7 = 449884473;
      this.f958 = 1975049923 ^ f957;
      var7 = m883(var7, 273001987);
      var7 = 1406006618 ^ var7;
      this.f956 = var1;
      int var10000 = 678755829 ^ var7;
   }

   public Future<?> getObject() {
      int var5 = 1797198745;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1492688075) {
         return this.f956;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1344300248) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 676259135
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1492688075
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 677439249
         );

         throw new IllegalAccessException();
      }
   }

   public void cancel() {
      int var7 = 461010405;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -606884056) {
         var7 = 1617513704;
         Future var3 = this.f956;
         boolean var2 = false;
         var3.cancel(var2);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 55207747) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1399691678) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (936078431 ^ var7)) {
            int var10000 = 2056637705 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -606884056 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1223541074 ^ var7)) {
               var10000 = 816851539 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 55207747 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (629623020 ^ var7)) {
                  var10000 = 430957713 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   static {
      f960[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f960[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f960[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f960[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f960[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f960[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f960[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f960[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f960[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f960[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f960[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f960[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f960[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f960[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f960[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var3 = new Random(-6337290060733081288L).nextInt();
      f957 = -758870481 ^ var3;
   }

   public static String sfrojyeuhd(byte[] var0, int var1) {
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
         byte[] var27 = f959;
         int var35 = f959.length;
         int var32 = var7 % var35;
         byte var28 = var27[var32];
         byte var23 = (byte)(var21 ^ var28);
         var0[var7] = var23;
         var7++;
      }
   }

   private static byte[] m882() {
      return new byte[]{43, 25, 22, 103, 6, 95, 33, 57, 85, 60, 77};
   }

   private static int m883(int var0, int var1) {
      return var0 ^ var1;
   }
}
