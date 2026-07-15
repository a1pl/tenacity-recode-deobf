package a.core.util;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import wrynmzmfnvfsyokt.mpmpknulvboktiny;

public final class C389 {
   private static final Minecraft f2362;
   private static int f2363;
   private transient int f2364;
   private static String[] f2365 = new String[15];

   private C389() {
      int var4 = 1597008696;
      super();

      while (true) {
         switch (mpmpknulvboktiny.qfpvatzwgxgvduzz(var4)) {
            case 141398156:
            case 847775111:
               this.f2364 = 45482953 ^ f2363;
               return;
            case 491152842:
               break;
            case 1934065628:
            default:
               throw new IllegalAccessException();
         }
      }
   }

   public static Vec3 getHitVec3(EntityLivingBase var0) {
      int var12 = 1127645422;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == 431228786) {
         var12 = 1531115172;
         EntityPlayerSP var4 = f2362.thePlayer;
         Vec3 var3 = var4.getPositionEyes(1.0F);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) == -635980510) {
            AxisAlignedBB var9 = var0.getEntityBoundingBox();
            return C274.clampVecToBox(var3, var9);
         } else {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -635980510) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1907847125);

            throw new IllegalAccessException("double");
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != -1270806101) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 1866664167
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 431228786
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var12) != 780994588
         );

         throw new IllegalAccessException();
      }
   }

   public static float[] getRotationsToVector(Vec3 var0) {
      int var20 = 9469872;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 75758976) {
         var20 = 1951892158;
         EntityPlayerSP var7 = f2362.thePlayer;
         Vec3 var5 = var7.getPositionEyes(1.0F);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1564731917) {
            do {
               while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -1564731917) {
               }
            } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != 868745907);

            throw new RuntimeException("double");
         }

         var20 = 1811964756;
         C36.Rotation var6 = C36.lookAt(var5, var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1610816163) {
            float[] var12 = new float[2];
            byte var3 = 0;
            float var15 = var6.getYaw();
            var12[var3] = var15;
            byte var14 = 1;
            float var17 = var6.getPitch();
            var12[var14] = var17;
            return var12;
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) != -662545821) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (1409170402 ^ var20)) {
            int var10000 = 1857596568 ^ var20;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 1610816163 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (479266709 ^ var20)) {
               var10000 = 557317618 ^ var20;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == 75758976 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var20) == (2038823706 ^ var20)) {
                  var10000 = 486779718 ^ var20;
                  throw new IOException();
               }
            }
         }
      }
   }

   public static float[] getRotations(EntityLivingBase var0) {
      int var6 = 1962103702;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -1483039565) {
         return getRotationsToVector(getHitVec3(var0));
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1483039565) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1436131509
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1521389683
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 339973312
         );

         throw new IOException();
      }
   }

   public static float generateYawNoise(float var0) {
      int var28 = 50164052;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 401312416) {
         var28 = 1209262521;
         double var8 = C415.nextFloat(var0, var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 1084165578) {
            var28 = 1345955969;
            long var3 = System.currentTimeMillis();
            double var15 = var3 % 2000L;
            double var19 = Math.sin(var15 / 200.0);
            double var21 = var19 * 0.5;
            float var12 = (float)(var8 + var21);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -2117254134) {
               return var12;
            }
         }
      }

      while (true) {
         while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1084165578) {
         }

         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (779529130 ^ var28)) {
            int var10000 = 2049525078 ^ var28;
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -2117254134 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1070701391 ^ var28)) {
               var10000 = 1299289793 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 401312416 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (2124649462 ^ var28)) {
                  var10000 = 2112091032 ^ var28;
                  if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -430499615 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (5000846 ^ var28)) {
                     var10000 = 1265349251 ^ var28;
                     throw new IllegalAccessException();
                  }
               }
            }
         }
      }
   }

   public static float generatePitchNoise(float var0) {
      int var28 = 1504391631;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -849768838) {
         var28 = 2103866642;
         double var8 = C415.nextFloat(var0, var0);
         if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == -348936045) {
            var28 = 572703815;
            long var3 = System.currentTimeMillis();
            double var15 = var3 % 1750L;
            double var19 = Math.cos(var15 / 150.0);
            double var21 = var19 * 0.3;
            float var12 = (float)(var8 + var21);
            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 286663225) {
               return var12;
            }
         }

         while (true) {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -348936045) {
            }

            if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (1616595084 ^ var28)) {
               int var10000 = 835415276 ^ var28;
               if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == 286663225 && mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) == (485703535 ^ var28)) {
                  var10000 = 767958161 ^ var28;
                  throw new IllegalAccessException();
               }
            }
         }
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != -849768838) {
            }
         } while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var28) != 1444068006);

         throw new IllegalAccessException("double");
      }
   }

   static {
      f2365[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
      f2365[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
      f2365[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
      f2365[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
      f2365[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
      f2365[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
      f2365[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
      f2365[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
      f2365[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
      f2365[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
      f2365[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
      f2365[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
      f2365[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
      f2365[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
      f2365[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
      int var6 = 1350526000;
      int var3 = new Random(-1866111040860133286L).nextInt();
      f2363 = 486568912 ^ var3;
      if (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) == -2080693886) {
         f2362 = Minecraft.getMinecraft();
      } else {
         do {
            while (mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -2080693886) {
            }
         } while (
            mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 1678889726
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != -1826119455
               || mpmpknulvboktiny.uzjqoqcmafkctsnf(var6) != 160680746
         );

         throw new IOException();
      }
   }

   public static String qafpfkpkst(byte[] var0, byte[] var1, int var2) {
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

   private static byte[] m2381() {
      return new byte[]{
         118,
         27,
         84,
         62,
         105,
         22,
         97,
         7,
         33,
         40,
         78,
         5,
         28,
         113,
         50,
         24,
         73,
         11,
         93,
         116,
         67,
         109,
         29,
         95,
         8,
         95,
         64,
         27,
         30,
         92,
         43,
         110,
         47,
         53,
         78,
         63,
         70,
         34,
         16,
         33,
         65,
         117,
         120,
         88,
         88,
         81,
         39,
         11,
         17,
         81,
         44,
         44,
         88,
         80,
         122,
         124,
         103
      };
   }
}
