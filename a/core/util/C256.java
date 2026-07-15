package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumChatFormatting;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public abstract class C256 {
   protected final Minecraft mc;
   private final String f1495;
   private final String f1496;
   private final String f1497;
   private final String[] f1498;
   public static boolean sendSuccess;
   private static int f1499;
   private transient int f1500;
   private static String[] f1501 = new String[15];

   public C256(String var1, String var2, String var3, String... var4) {
      this.f1500 = 1124595669 ^ f1499;
      Minecraft var6 = Minecraft.getMinecraft();
      this.mc = var6;
      this.f1495 = var1;
      this.f1496 = var2;
      this.f1497 = var3;
      this.f1498 = var4;
   }

   public abstract void execute(String[] var1);

   public String getName() {
      int var5 = 1397330750;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1706255886) {
         return this.f1495;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1706255886) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 392889533
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 737168066
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 854775082
         );

         throw new IllegalAccessException();
      }
   }

   public void sendChatWithPrefix(String var1) {
      int var6 = 872999892;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1605935455) {
         var6 = 1619394251;
         if (sendSuccess) {
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 70252123) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1778534317) {
                  }
               } while (
                  mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 207778281
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 70252123
                     || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1856224038
               );

               throw new IllegalAccessException();
            }

            var6 = 979656297;
            C129.print(var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -752684215) {
               do {
                  while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -752684215) {
                  }
               } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1356413282);

               throw new IOException("double");
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1605935455) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 984284549);

         throw new IllegalAccessException("double");
      }
   }

   public void sendChatError(String var1) {
      int var7 = 1087227601;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 107886218) {
         var7 = 341732809;
         String var2 = juqjqpdnqh(m1301(), m1300(), var7);
         EnumChatFormatting var3 = EnumChatFormatting.RED;
         C129.print(var2, var3, var1);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1561104824) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) != 107886218) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1052797061 ^ var7)) {
            int var10000 = 720876853 ^ var7;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == 3392728 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (869259228 ^ var7)) {
               var10000 = 910158221 ^ var7;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == -1561104824 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var7) == (1581129417 ^ var7)) {
                  var10000 = 471811690 ^ var7;
                  throw new IllegalAccessException();
               }
            }
         }
      }
   }

   public void sendChatWithInfo(String var1) {
      int var8 = 452479710;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -675129616) {
         var8 = 707466911;
         if (!sendSuccess) {
            return;
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1364767993) {
            var8 = 799420077;
            String var5 = juqjqpdnqh(m1302(), m1300(), var8);
            EnumChatFormatting var3 = EnumChatFormatting.BLUE;
            C129.print(var5, var3, var1);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 2100393321) {
               return;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) != 2100393321) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1698516480 ^ var8)) {
            int var10000 = 1567778942 ^ var8;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == -675129616 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (1281702411 ^ var8)) {
               var10000 = 2060067307 ^ var8;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1876712872 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (191043800 ^ var8)) {
                  var10000 = 474756575 ^ var8;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == 1364767993 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var8) == (315549726 ^ var8)) {
                     var10000 = 2120153284 ^ var8;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   public void usage() {
      int var10 = 585838744;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 391742657) {
         var10 = 1910871456;
         StringBuilder var1 = new StringBuilder();
         String var5 = juqjqpdnqh(m1303(), m1300(), var10);
         StringBuilder var2 = var1.append(var5);
         String var7 = this.f1497;
         C129.error(var2.append(var7).toString());
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == -1892897533) {
            return;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) != -1892897533) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (908274574 ^ var10)) {
            int var10000 = 453964223 ^ var10;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 1752412042 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (825666613 ^ var10)) {
               var10000 = 872883047 ^ var10;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == 391742657 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var10) == (351760911 ^ var10)) {
                  var10000 = 721874039 ^ var10;
                  throw new RuntimeException();
               }
            }
         }
      }
   }

   public String getUsage() {
      int var5 = 588888099;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 416137497) {
         return this.f1497;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1047182166) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 260956649
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 416137497
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 967230019
         );

         throw new IOException();
      }
   }

   public String getDescription() {
      int var5 = 2007925658;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1116463917) {
         return this.f1496;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1116463917) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 242193818
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1843510903
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1397879338
         );

         throw new IOException();
      }
   }

   public String[] getOtherPrefixes() {
      int var5 = 206820872;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1654566976) {
         return this.f1498;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1654566976) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 771767854
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1935261583
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2098878363
         );

         throw new IOException();
      }
   }

   static {
      f1501[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f1501[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f1501[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f1501[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f1501[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f1501[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f1501[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f1501[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f1501[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f1501[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f1501[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f1501[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f1501[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f1501[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f1501[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 1831851745;
      int var3 = new Random(-292406697399282043L).nextInt();
      f1499 = 959979115 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == 1769912075) {
         sendSuccess = true;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1769912075) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1773726948
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2127929758
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 214435547
         );

         throw new IllegalAccessException();
      }
   }

   public static String juqjqpdnqh(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m1300() {
      return new byte[]{
         79,
         44,
         49,
         93,
         10,
         70,
         35,
         87,
         1,
         72,
         112,
         34,
         72,
         108,
         95,
         39,
         91,
         78,
         122,
         25,
         86,
         56,
         2,
         73,
         79,
         38,
         1,
         11,
         112,
         98,
         11,
         54,
         15,
         27,
         47,
         88,
         55,
         31,
         64,
         61,
         95,
         17,
         93,
         117,
         117,
         127,
         105,
         75,
         13,
         44,
         65,
         3,
         54,
         79,
         25,
         123,
         53,
         119,
         71,
         87,
         100,
         30,
         125,
         31,
         8,
         6,
         21,
         3,
         104,
         73,
         21,
         104,
         34,
         90,
         123,
         93,
         88,
         32,
         119,
         51,
         57,
         66,
         43,
         48,
         85,
         110,
         8,
         62,
         106,
         35,
         124,
         78,
         54,
         90,
         29,
         62,
         24,
         98,
         117,
         40,
         26,
         45,
         127,
         42,
         64,
         57,
         38,
         18,
         45,
         104,
         98,
         6,
         54,
         30,
         31,
         88,
         42,
         8,
         45,
         55
      };
   }

   private static byte[] m1301() {
      return new byte[]{-126, -25, 0, 47, 57, 6, 27, 21, 56, 20, 68, 97};
   }

   private static byte[] m1302() {
      return new byte[]{-122, -22, 8, 32, 56, 24, 19, 6, 54, 16};
   }

   private static byte[] m1303() {
      return new byte[]{-128, -22, 0, 56, 50, 2, 18, 2, 52, 25, 65, 126, 121, 102, 103, 48};
   }
}
