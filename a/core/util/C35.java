package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public abstract class C35 extends C210 {
   private final String f180;
   private final String f181;
   private final String f182;
   private final String f183;
   private final String f184;
   private final String f185;
   private final boolean f186;
   private boolean f187;
   private C406 f188;
   private static int f189;
   private transient int f190;
   private static byte[] f191 = m156();
   private static String[] f192 = new String[15];

   public int minutesSinceLastUpdate() {
      int var17 = 276128156;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) == -2085942048) {
         float var4 = (float)System.currentTimeMillis();
         float var5 = var4 / 1000.0F;
         float var13 = (float)Long.parseLong(this.f185);
         float var6 = var5 - var13;
         return (int)(var6 / 60.0F);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 1455121361) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 142724730
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != -2085942048
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var17) != 695292387
         );

         throw new RuntimeException();
      }
   }

   public int daysSinceLastUpdate() {
      int var21 = 1929290114;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) == -1745548269) {
         float var4 = (float)System.currentTimeMillis();
         float var5 = var4 / 1000.0F;
         float var15 = (float)Long.parseLong(this.f185);
         float var6 = var5 - var15;
         float var7 = var6 / 60.0F;
         float var8 = var7 / 60.0F;
         return (int)(var8 / 24.0F);
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 98162609) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 1099424911
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != -1745548269
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var21) != 445069562
         );

         throw new RuntimeException();
      }
   }

   public String getName() {
      int var5 = 842200822;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1852328015) {
         return this.f180;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -599082365) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1850795472
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1852328015
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1902667692
         );

         throw new IllegalAccessException();
      }
   }

   public String getDescription() {
      int var5 = 719635658;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1462117969) {
         return this.f181;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1837537904) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1770287896
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1462117969
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 922410737
         );

         throw new IllegalAccessException();
      }
   }

   public String getShareCode() {
      int var5 = 876788083;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1575629927) {
         return this.f182;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1575629927) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 845631578
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1711009366
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 500365536
         );

         throw new IOException();
      }
   }

   public String getAuthor() {
      int var5 = 1931952801;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1724246773) {
         return this.f183;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1615522481) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1112768147
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1724246773
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 713480272
         );

         throw new RuntimeException();
      }
   }

   public String getVersion() {
      int var5 = 584165397;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 378355881) {
         return this.f184;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 378355881) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 885301019
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1967277354
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1367310976
         );

         throw new RuntimeException();
      }
   }

   public String getLastUpdated() {
      int var5 = 1530182783;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -643439622) {
         return this.f185;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -643439622) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1175937191
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -252606872
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2104554824
         );

         throw new RuntimeException();
      }
   }

   public boolean isOwnership() {
      int var5 = 1861719381;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 2008853163) {
         return this.f186;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -401864014) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1146553815
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2008853163
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2124523108
         );

         throw new IOException();
      }
   }

   public boolean isPinned() {
      int var5 = 1296898246;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1785251378) {
         return this.f187;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1756893288) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 843310501
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1785251378
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 865696073
         );

         throw new IllegalAccessException();
      }
   }

   public C406 getVotes() {
      int var5 = 173180068;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1385440544) {
         return this.f188;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1385440544) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 780534464
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1078638935
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1701986829
         );

         throw new RuntimeException();
      }
   }

   public void setPinned(boolean var1) {
      int var6 = 1688000727;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 619103931) {
         this.f187 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 619103931) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1827690291
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -812658191
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1056092578
         );

         throw new RuntimeException();
      }
   }

   public void setVotes(C406 var1) {
      int var6 = 950572928;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -985351167) {
         this.f188 = var1;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -985351167) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 784907186
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1647801531
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1902604708
         );

         throw new IllegalAccessException();
      }
   }

   public C35(String var1, String var2, String var3, String var4, String var5, String var6, boolean var7) {
      int var29 = 475551720;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
            case 116078089:
            case 1744527104:
               var29 = 1304527144;
               this.f190 = 1542647651 ^ f189;

               label21:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var29)) {
                     case 111585276:
                        var29 = 1157044439;
                        break label21;
                     case 455817096:
                        break;
                     case 639254120:
                     default:
                        throw new IllegalAccessException();
                     case 1219304994:
                        break label21;
                  }
               }

               var29 = 1075743067 ^ var29;
               C406 var9 = new C406(0, 0);
               this.f188 = var9;
               int var10000 = 292732795 ^ var29;
               this.f180 = var1;
               this.f181 = var2;
               this.f182 = var3;
               this.f183 = var4;
               this.f184 = var5;
               this.f185 = var6;
               this.f186 = var7;
               return;
            case 615427216:
            default:
               throw new IllegalAccessException();
            case 1941951421:
         }
      }
   }

   static {
      f192[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
      f192[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
      f192[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
      f192[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
      f192[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
      f192[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
      f192[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
      f192[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
      f192[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
      f192[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
      f192[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
      f192[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
      f192[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
      f192[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
      f192[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
      int var3 = new Random(3124455057213039755L).nextInt();
      f189 = -1359354898 ^ var3;
   }

   public static String botudhvpmz(byte[] var0, int var1) {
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
         byte[] var28 = f191;
         int var35 = f191.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m156() {
      return new byte[]{
         37,
         19,
         83,
         41,
         28,
         37,
         85,
         111,
         93,
         24,
         96,
         19,
         18,
         25,
         36,
         21,
         125,
         12,
         38,
         38,
         66,
         84,
         18,
         18,
         114,
         26,
         125,
         9,
         60,
         13,
         65,
         86,
         16,
         64,
         110,
         99,
         76,
         116,
         73,
         35,
         105,
         94,
         111,
         51,
         126,
         53,
         54,
         3,
         112,
         79,
         13,
         74,
         37,
         32,
         112,
         80,
         30,
         79,
         8,
         64,
         36,
         78,
         100,
         10,
         82
      };
   }
}
