package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Timer;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C104 implements C387 {
   private static int f591;
   private transient int f592;
   private static byte[] f593 = m430();
   private static String[] f594 = new String[19];

   public C104() {
      int var4 = 2021918080;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 159363628:
            case 1574660620:
               this.f592 = 1698696190 ^ f591;
               return;
            case 173182146:
               break;
            case 910552689:
            default:
               throw new RuntimeException();
         }
      }
   }

   public void setTimer(float var1) {
      int var7 = 806949980;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -2134334751) {
         var7 = 1423261249;
         Timer var4 = mc.timer;
         var4.timerSpeed = var1;
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1498811894) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -1498811894) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 1247081034);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != -2134334751) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 422095721
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 37968291
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 850963922
         );

         throw new IOException();
      }
   }

   public boolean isSinglePlayer() {
      int var5 = 1656670407;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 368461371) {
         return mc.isSingleplayer();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -355751576) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 361658796
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 368461371
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2072754526
         );

         throw new RuntimeException();
      }
   }

   public float timer() {
      int var6 = 598704726;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 494670513) {
         return mc.timer.timerSpeed;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1991900971) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1985767347
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 494670513
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1980040866
         );

         throw new IOException();
      }
   }

   public List<EntityLivingBase> getLivingEntities() {
      int var14 = 776315950;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) == 1915560305) {
         Stream var5 = mc.theWorld.getLoadedEntityList().stream();
         Predicate var2 = var0 -> {
            int var5x = 402306306;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == -1076516848) {
               return var0 instanceof EntityLivingBase;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1633287873) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1962218411
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -1076516848
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1147473278
               );

               throw new RuntimeException();
            }
         };
         Stream var6 = var5.filter(var2);
         Function var10 = var0 -> {
            int var5x = 749535035;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) == 1701312985) {
               return (EntityLivingBase)var0;
            } else {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != -651523448) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1291956657
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1701312985
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5x) != 1657509127
               );

               throw new IllegalAccessException();
            }
         };
         Stream var7 = var6.map(var10);
         Collector var11 = Collectors.toList();
         return var7.collect(var11);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1348609304) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1469092620
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 1915560305
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var14) != 521070990
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f594[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
      f594[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
      f594[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
      f594[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
      f594[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
      f594[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
      f594[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
      f594[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
      f594[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
      f594[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
      f594[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f594[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
      f594[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
      f594[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
      f594[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
      f594[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
      f594[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
      f594[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
      f594[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-7114075505875459228L).nextInt();
      f591 = 2035778035 ^ var3;
   }

   public static String ukpdbliric(byte[] var0, int var1) {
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
         byte[] var28 = f593;
         int var35 = f593.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m430() {
      return new byte[]{
         22,
         81,
         23,
         34,
         1,
         79,
         83,
         114,
         32,
         99,
         55,
         46,
         5,
         103,
         34,
         89,
         28,
         88,
         107,
         77,
         8,
         65,
         4,
         32,
         37,
         97,
         27,
         43,
         63,
         94,
         127,
         126,
         119,
         69,
         118,
         86,
         19,
         123,
         20,
         17,
         51,
         16,
         62,
         13,
         90,
         4,
         107,
         88,
         41,
         21,
         66,
         57,
         53,
         38,
         60,
         38,
         66,
         103,
         127,
         19,
         88,
         43,
         70,
         6,
         85,
         33,
         14,
         102,
         109,
         59,
         68,
         55,
         2,
         74,
         74,
         28,
         126,
         48,
         60,
         86,
         63,
         78,
         66,
         65,
         33,
         38,
         35,
         102,
         51,
         92,
         127,
         111,
         82,
         41,
         109,
         6,
         106,
         80,
         104,
         107,
         73,
         21,
         58,
         116,
         116,
         114,
         86,
         24,
         94,
         77,
         30,
         12,
         85
      };
   }
}
