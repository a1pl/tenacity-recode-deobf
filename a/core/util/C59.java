package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public class C59 {
   private final EntityLivingBase f276;
   private final String f277;
   private final String f278;
   private final String f279;
   private final String f280;
   private final String f281;
   private final String f282;
   private final boolean f283;
   private static int f284;
   private transient int f285;
   private static byte[] f286 = m185();
   private static String[] f287 = new String[18];

   public C59(EntityLivingBase var1) {
      int var32 = 421050146;
      super();

      boolean var29;
      label40:
      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
            case 10484681:
            case 1108787181:
               var32 = 1179118081;
               this.f285 = 130300296 ^ f284;

               label37:
               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                     case 137040678:
                        var32 = 16938863;
                        break label37;
                     case 557438354:
                        break;
                     case 705657765:
                     default:
                        throw new IllegalAccessException();
                     case 1468210524:
                        break label37;
                  }
               }

               var32 = 537304719 ^ var32;
               this.f276 = var1;
               var32 = 1226109937 ^ var32;
               String var14 = C447.getRandomState();
               this.f277 = var14;
               var32 = 797831999 ^ var32;
               String var17 = C447.randomAlphaNumeric(9).toUpperCase();
               this.f278 = var17;
               var32 = 1210203795 ^ var32;
               String var18 = C447.randomDOB();
               this.f279 = var18;
               var32 = 945922073 ^ var32;
               String var21 = C447.randomExpirationDate(this.f279);
               this.f280 = var21;
               var32 = 499421129 ^ var32;
               String var22 = C447.getTopAddress();
               this.f281 = var22;
               var32 = 886341007 ^ var32;
               String var25 = C447.getBottomAddress(this.f277);
               this.f282 = var25;
               var32 = 1171270241 ^ var32;
               double var26 = Math.random();
               if (!(var26 > 0.2)) {
                  var32 = 435715628 ^ var32;
                  var29 = false;
                  var32 = 2019952995 ^ var32;
                  break label40;
               }

               var32 = 1700454503 ^ var32;
               var29 = true;

               while (true) {
                  switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var32)) {
                     case 144991373:
                        var32 ^= 79992616;
                        break label40;
                     case 150551421:
                        break;
                     case 538341959:
                     default:
                        throw new IllegalAccessException();
                     case 634882952:
                        break label40;
                  }
               }
            case 655592066:
               break;
            case 834723349:
            default:
               throw new IllegalAccessException();
         }
      }

      this.f283 = var29;
      int var10000 = 1226948752 ^ var32;
   }

   public EntityLivingBase getPlayer() {
      int var5 = 927897998;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1166750607) {
         return this.f276;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -652626823) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 980413567
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1166750607
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 496428091
         );

         throw new IOException();
      }
   }

   public String getState() {
      int var5 = 876384697;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1578857015) {
         return this.f277;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1578857015) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 969769852
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 553868434
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1031595730
         );

         throw new IOException();
      }
   }

   public String getLiscenseNumber() {
      int var5 = 1009672081;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -512557943) {
         return this.f278;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -512557943) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 200875268
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1101119437
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 898528128
         );

         throw new IOException();
      }
   }

   public String getDOB() {
      int var5 = 854028915;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -1757703271) {
         return this.f279;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1554161776) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1579894409
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1757703271
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1228754711
         );

         throw new RuntimeException();
      }
   }

   public String getExpirationDate() {
      int var5 = 1511875734;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == -789896014) {
         return this.f280;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -789896014) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 2095124768
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 736594305
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1484702678
         );

         throw new RuntimeException();
      }
   }

   public String getTopAddress() {
      int var5 = 206969644;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1655757152) {
         return this.f281;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -1956048560) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 893568567
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1655757152
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 381515857
         );

         throw new IllegalAccessException();
      }
   }

   public String getBottomAddress() {
      int var5 = 642940803;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 848559129) {
         return this.f282;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -2103977320) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1696584900
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 848559129
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1064018501
         );

         throw new IllegalAccessException();
      }
   }

   public boolean isMale() {
      int var5 = 1322508535;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) == 1990133690) {
         return this.f283;
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != -151948199) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 616313058
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 1990133690
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var5) != 628583686
         );

         throw new IllegalAccessException();
      }
   }

   static {
      f287[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      f287[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
      int var3 = new Random(-1635203728629134460L).nextInt();
      f284 = -1646971366 ^ var3;
   }

   public static String fafwxvlvlx(byte[] var0, int var1) {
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
         byte[] var28 = f286;
         int var35 = f286.length;
         int var32 = var9 % var35;
         byte var29 = var28[var32];
         byte var25 = (byte)(var23 ^ var29);
         var0[var9] = var25;
         var9++;
      }
   }

   private static byte[] m185() {
      return new byte[]{
         26,
         41,
         108,
         38,
         52,
         50,
         79,
         112,
         74,
         25,
         74,
         62,
         54,
         57,
         43,
         68,
         1,
         58,
         49,
         81,
         56,
         87,
         80,
         10,
         46,
         61,
         119,
         80,
         28,
         119,
         74,
         82,
         33,
         78,
         122,
         64,
         68,
         87,
         109,
         62,
         118,
         113,
         87,
         17,
         58,
         106,
         58,
         113,
         103,
         91,
         33,
         24,
         43,
         104,
         57,
         1,
         3,
         27,
         43,
         123,
         26,
         100,
         8,
         111,
         27,
         31,
         62,
         125,
         5,
         72,
         85,
         32,
         109,
         27,
         31,
         17,
         2,
         10,
         67,
         90,
         59,
         97,
         40,
         62,
         94,
         68,
         44,
         31,
         56
      };
   }
}
