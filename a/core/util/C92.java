package a.core.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.NonNull;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C92 {
   private static final ScheduledExecutorService f504;
   private static final ExecutorService f505;
   private static int f506;
   private transient int f507;
   private static String f508 = ByteBuffer.wrap(m361()).asCharBuffer().toString();
   private static String[] f509 = new String[13];

   public C92() {
      int var4 = 2051254500;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 216231290:
            case 1472720679:
               var4 = 220531764;
               this.f507 = 215471105 ^ f506;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
                     case 158845569:
                     case 333954505:
                        return;
                     case 1231148916:
                        break;
                     case 1610006480:
                     default:
                        throw new IllegalAccessException();
                  }
               }
            case 829314939:
               break;
            case 2090677374:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   public static void schedule(Runnable var0, long var1, long var3, TimeUnit var5) {
      int var16 = 565515345;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) == 229155465) {
         var16 = 626947562;
         ScheduledExecutorService var6 = f504;
         var6.scheduleAtFixedRate(var0, var1, var3, var5);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 720613201) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 720613201) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 2058390282);

            throw new RuntimeException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != -950160901) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 2019143210
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 229155465
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var16) != 1993908183
         );

         throw new RuntimeException();
      }
   }

   public static ScheduledFuture<?> schedule(Runnable var0, long var1, TimeUnit var3) {
      int var12 = 1455872368;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -1237922942) {
         ScheduledExecutorService var4 = f504;
         return var4.schedule(var0, var1, var3);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -797295120) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 344582664
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1237922942
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1529237251
         );

         throw new IOException();
      }
   }

   public static int getTotal() {
      return ((ThreadPoolExecutor)f505).getActiveCount();
   }

   public static void runAsync(Runnable var0) {
      int var5 = 373372011;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1307991208) {
         var5 = 986042042;
         ExecutorService var1 = f505;
         var1.execute(var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -701598255) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -701598255) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1813840933
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1954713945
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1867339470
            );

            throw new IOException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1307991208) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 615975511);

         throw new IOException("double");
      }
   }

   static {
      f509[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f509[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
      f509[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
      f509[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
      f509[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
      f509[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
      f509[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
      f509[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
      f509[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
      f509[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
      f509[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
      f509[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
      f509[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
      int var10 = 2063619681;
      int var7 = new Random(2106575968883681395L).nextInt();
      f506 = 1853897389 ^ var7;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -670911733) {
         var10 = 1477428972;
         byte var0 = 3;
         ThreadFactory var1 = new ThreadFactory() {
            private final AtomicInteger f606;
            private static int f607;
            private transient int f608;
            private static byte[] f609 = m431();
            private static String[] f610 = new String[15];

            {
               int var7x = 124730769;
               m434(var7x, 1315300040);
               this.f608 = 2061334349 ^ f607;
               AtomicInteger var2 = new AtomicInteger(0);
               this.f606 = var2;
            }

            @Override
            public Thread newThread(@NonNull Runnable var1) {
               int var17 = 753335287;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1731715001) {
                  var17 = 854378376;
                  if (var1 != null) {
                     var17 = m434(var17, 42656577);
                     StringBuilder var4 = new StringBuilder();
                     String var11 = mlasytrzdw(m433(), var17);
                     StringBuilder var8 = var4.append(var11);
                     int var14 = this.f606.incrementAndGet();
                     String var10x = var8.append(var14).toString();
                     return new Thread(var1, var10x);
                  } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -1754907583) {
                     var17 = 621341589;
                     String var7x = mlasytrzdw(m432(), var17);
                     NullPointerException var6 = new NullPointerException(var7x);
                     throw var6;
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -1754907583) {
                        }
                     } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1108901471);

                     throw new RuntimeException("double");
                  }
               } else {
                  do {
                     while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1731715001) {
                     }
                  } while (
                     mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 964015884
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2093930935
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1484149507
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 675765417
                        || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1485118273
                  );

                  throw new IllegalAccessException();
               }
            }

            static {
               f610[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f610[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f610[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
               f610[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
               f610[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
               f610[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
               f610[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
               f610[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
               f610[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
               f610[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
               f610[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
               f610[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
               f610[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
               f610[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
               f610[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
               int var3 = new Random(3223197604880719230L).nextInt();
               f607 = -1704747582 ^ var3;
            }

            public static String mlasytrzdw(byte[] var0x, int var1x) {
               byte[] var6 = Integer.toString(var1x).getBytes();
               int var7x = 0;

               while (true) {
                  int var15 = var0x.length;
                  if (var7x >= var15) {
                     Charset var29 = StandardCharsets.UTF_16;
                     return new String(var0x, var29);
                  }

                  byte var18 = var0x[var7x];
                  int var33 = var6.length;
                  int var30 = var7x % var33;
                  byte var26 = var6[var30];
                  byte var20 = (byte)(var18 ^ var26);
                  var0x[var7x] = var20;
                  byte var21 = var0x[var7x];
                  byte[] var27 = f609;
                  int var35 = f609.length;
                  int var32 = var7x % var35;
                  byte var28 = var27[var32];
                  byte var23 = (byte)(var21 ^ var28);
                  var0x[var7x] = var23;
                  var7x++;
               }
            }

            private static byte[] m431() {
               return new byte[]{
                  10,
                  89,
                  77,
                  38,
                  2,
                  78,
                  103,
                  65,
                  118,
                  39,
                  100,
                  39,
                  116,
                  122,
                  124,
                  5,
                  12,
                  15,
                  11,
                  126,
                  85,
                  86,
                  59,
                  115,
                  77,
                  18,
                  50,
                  32,
                  104,
                  118,
                  11,
                  49,
                  25,
                  89,
                  63,
                  63,
                  97,
                  116,
                  108,
                  111,
                  98,
                  52,
                  113,
                  98,
                  23,
                  72,
                  9,
                  51,
                  3,
                  16,
                  29,
                  95,
                  37,
                  116,
                  3,
                  17,
                  118,
                  29,
                  34,
                  22,
                  96,
                  29,
                  114,
                  7,
                  61,
                  38,
                  68,
                  14,
                  89,
                  31,
                  23,
                  48,
                  28,
                  63,
                  4,
                  62,
                  28,
                  93,
                  9,
                  84,
                  102,
                  93,
                  124,
                  36,
                  94,
                  92,
                  73,
                  93,
                  77,
                  49,
                  7,
                  12,
                  102,
                  60,
                  84,
                  100
               };
            }

            private static byte[] m432() {
               return new byte[]{
                  -62,
                  -108,
                  124,
                  103,
                  54,
                  95,
                  82,
                  16,
                  79,
                  98,
                  86,
                  54,
                  71,
                  35,
                  77,
                  81,
                  52,
                  68,
                  61,
                  39,
                  100,
                  0,
                  15,
                  38,
                  120,
                  10,
                  11,
                  120,
                  90,
                  40,
                  56,
                  107,
                  40,
                  65,
                  7,
                  104,
                  87,
                  51,
                  93,
                  48,
                  86,
                  105,
                  68,
                  122,
                  46,
                  28,
                  59,
                  119,
                  48,
                  80,
                  44,
                  74,
                  29,
                  36,
                  53,
                  80,
                  71,
                  14,
                  22,
                  73,
                  85,
                  80,
                  75,
                  93,
                  15,
                  123
               };
            }

            private static byte[] m433() {
               return new byte[]{
                  -52,
                  -105,
                  127,
                  66,
                  50,
                  27,
                  83,
                  26,
                  65,
                  126,
                  85,
                  118,
                  68,
                  35,
                  76,
                  69,
                  57,
                  65,
                  51,
                  98,
                  103,
                  53,
                  11,
                  32,
                  121,
                  79,
                  5,
                  125,
                  89,
                  32,
                  59,
                  116,
                  41,
                  1,
                  10,
                  109,
                  89,
                  33,
                  94,
                  114
               };
            }

            private static int m434(int var0x, int var1x) {
               return var1x ^ var0x;
            }
         };
         f504 = Executors.newScheduledThreadPool(var0, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1065470110) {
            ThreadFactory var3 = new ThreadFactory() {
               private final AtomicInteger f2423;
               private static int f2424;
               private transient int f2425;
               private static String f2426 = ByteBuffer.wrap(m2428()).asCharBuffer().toString();
               private static String[] f2427 = new String[13];

               {
                  int var7 = 608631724;

                  while (true) {
                     switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var7)) {
                        case 105489371:
                        case 1144555311:
                           this.f2425 = 1970562880 ^ f2424;
                           AtomicInteger var2 = new AtomicInteger(0);
                           this.f2423 = var2;
                           return;
                        case 131199281:
                           break;
                        case 133007874:
                        default:
                           throw new IllegalAccessException();
                     }
                  }
               }

               @Override
               public Thread newThread(@NonNull Runnable var1) {
                  int var17 = 47612240;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 380897920) {
                     var17 = 168339571;
                     if (var1 != null) {
                        var17 = m2429(var17, 1985877965);
                        StringBuilder var4 = new StringBuilder();
                        String var11 = pkithldiha(m2427(), var17);
                        StringBuilder var8 = var4.append(var11);
                        int var14 = this.f2423.incrementAndGet();
                        String var10 = var8.append(var14).toString();
                        return new Thread(var1, var10);
                     } else if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == 1346716568) {
                        var17 = 561372242;
                        String var7 = pkithldiha(m2426(), var17);
                        NullPointerException var6 = new NullPointerException(var7);
                        throw var6;
                     } else {
                        do {
                           while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1346716568) {
                           }
                        } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 84875754);

                        throw new IOException("double");
                     }
                  } else {
                     do {
                        while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 196010641) {
                        }
                     } while (
                        mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1200188921
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 380897920
                           || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1738694935
                     );

                     throw new RuntimeException();
                  }
               }

               static {
                  f2427[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
                  f2427[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
                  f2427[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
                  f2427[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
                  f2427[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
                  f2427[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
                  f2427[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
                  f2427[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
                  f2427[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
                  f2427[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
                  f2427[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
                  f2427[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
                  f2427[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
                  int var3 = new Random(-8616080658916841364L).nextInt();
                  f2424 = -1758625867 ^ var3;
               }

               public static String pkithldiha(byte[] var0x, int var1x) {
                  byte[] var8 = Integer.toString(var1x).getBytes();
                  byte var16 = var0x[0];
                  int var17 = var16 & 255;
                  int var18 = var17 << 24;
                  byte var39 = var0x[1];
                  int var40 = var39 & 255;
                  int var41 = var40 << 16;
                  int var19 = var18 | var41;
                  byte var43 = var0x[2];
                  int var44 = var43 & 255;
                  int var45 = var44 << 8;
                  int var20 = var19 | var45;
                  byte var47 = var0x[3];
                  int var48 = var47 & 255;
                  int var9 = var20 | var48;
                  byte var23 = var0x[4];
                  int var24 = var23 & 255;
                  int var25 = var24 << 24;
                  byte var53 = var0x[5];
                  int var54 = var53 & 255;
                  int var55 = var54 << 16;
                  int var26 = var25 | var55;
                  byte var57 = var0x[6];
                  int var58 = var57 & 255;
                  int var59 = var58 << 8;
                  int var27 = var26 | var59;
                  byte var61 = var0x[7];
                  int var62 = var61 & 255;
                  int var10x = var27 | var62;
                  String var29 = f2426;
                  int var84 = var10x + var9;
                  String var30 = var29.substring(var10x, var84);
                  Charset var64 = StandardCharsets.UTF_16BE;
                  byte[] var11 = var30.getBytes(var64);
                  int var12 = 0;

                  while (true) {
                     int var66 = var11.length;
                     if (var12 >= var66) {
                        Charset var89 = StandardCharsets.UTF_16BE;
                        return new String(var11, var89);
                     }

                     byte var86 = var11[var12];
                     int var93 = var8.length;
                     int var92 = var12 % var93;
                     byte var91 = var8[var92];
                     byte var88 = (byte)(var86 ^ var91);
                     var11[var12] = var88;
                     var12++;
                  }
               }

               private static byte[] m2426() {
                  return new byte[]{0, 0, 0, 32, 0, 0, 0, 0};
               }

               private static byte[] m2427() {
                  return new byte[]{0, 0, 0, 15, 0, 0, 0, 32};
               }

               private static byte[] m2428() {
                  return new byte[]{
                     53,
                     68,
                     49,
                     19,
                     55,
                     91,
                     50,
                     71,
                     50,
                     21,
                     54,
                     92,
                     51,
                     86,
                     50,
                     64,
                     52,
                     89,
                     53,
                     83,
                     49,
                     87,
                     55,
                     18,
                     50,
                     90,
                     50,
                     90,
                     54,
                     95,
                     51,
                     26,
                     50,
                     92,
                     52,
                     71,
                     53,
                     90,
                     49,
                     95,
                     55,
                     18,
                     50,
                     86,
                     50,
                     64,
                     54,
                     69,
                     51,
                     23,
                     50,
                     91,
                     52,
                     65,
                     53,
                     22,
                     49,
                     93,
                     55,
                     71,
                     50,
                     88,
                     50,
                     89,
                     50,
                     100,
                     56,
                     83,
                     48,
                     91,
                     57,
                     88,
                     54,
                     85,
                     50,
                     89,
                     56,
                     66,
                     48,
                     76,
                     57,
                     20,
                     54,
                     119,
                     50,
                     67,
                     56,
                     79,
                     48,
                     91,
                     57,
                     90,
                     54,
                     27
                  };
               }

               private static int m2429(int var0x, int var1x) {
                  return var1x ^ var0x;
               }
            };
            f505 = Executors.newCachedThreadPool(var3);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1065470110) {
               }
            } while (
               mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1663639990
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1792337610
                  || mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1113108208
            );

            throw new IllegalAccessException();
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -670911733) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != 1526536955);

         throw new IllegalAccessException("double");
      }
   }

   public static String spnpugnzdu(byte[] var0, int var1) {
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
      String var29 = f508;
      int var84 = var10 + var9;
      String var30 = var29.substring(var10, var84);
      Charset var64 = StandardCharsets.UTF_16BE;
      byte[] var11 = var30.getBytes(var64);
      int var12 = 0;

      while (true) {
         int var66 = var11.length;
         if (var12 >= var66) {
            Charset var89 = StandardCharsets.UTF_16BE;
            return new String(var11, var89);
         }

         byte var86 = var11[var12];
         int var93 = var8.length;
         int var92 = var12 % var93;
         byte var91 = var8[var92];
         byte var88 = (byte)(var86 ^ var91);
         var11[var12] = var88;
         var12++;
      }
   }

   private static byte[] m361() {
      return new byte[0];
   }
}
