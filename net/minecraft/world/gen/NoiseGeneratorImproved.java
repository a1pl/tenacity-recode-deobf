package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorImproved extends NoiseGenerator {
   private int[] permutations = new int[512];
   public double xCoord;
   public double yCoord;
   public double zCoord;
   private static final double[] field_152381_e = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
   private static final double[] field_152382_f = new double[]{1.0, 1.0, -1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0};
   private static final double[] field_152383_g = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};
   private static final double[] field_152384_h = new double[]{1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 1.0, -1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, -1.0, 0.0};
   private static final double[] field_152385_i = new double[]{0.0, 0.0, 0.0, 0.0, 1.0, 1.0, -1.0, -1.0, 1.0, 1.0, -1.0, -1.0, 0.0, 1.0, 0.0, -1.0};

   public NoiseGeneratorImproved() {
      this(new Random());
   }

   public NoiseGeneratorImproved(Random var1) {
      this.xCoord = var1.nextDouble() * 256.0;
      this.yCoord = var1.nextDouble() * 256.0;
      this.zCoord = var1.nextDouble() * 256.0;
      int var2 = 0;

      while (var2 < 256) {
         this.permutations[var2] = var2++;
      }

      for (int var5 = 0; var5 < 256; var5++) {
         int var3 = var1.nextInt(256 - var5) + var5;
         int var4 = this.permutations[var5];
         this.permutations[var5] = this.permutations[var3];
         this.permutations[var3] = var4;
         this.permutations[var5 + 256] = this.permutations[var5];
      }
   }

   public final double lerp(double var1, double var3, double var5) {
      return var3 + var1 * (var5 - var3);
   }

   public final double func_76309_a(int var1, double var2, double var4) {
      int var6 = var1 & 15;
      return field_152384_h[var6] * var2 + field_152385_i[var6] * var4;
   }

   public final double grad(int var1, double var2, double var4, double var6) {
      int var8 = var1 & 15;
      return field_152381_e[var8] * var2 + field_152382_f[var8] * var4 + field_152383_g[var8] * var6;
   }

   public void populateNoiseArray(
      double[] var1, double var2, double var4, double var6, int var8, int var9, int var10, double var11, double var13, double var15, double var17
   ) {
      if (var9 == 1) {
         int var27 = 0;
         double var28 = 1.0 / var17;

         for (int var30 = 0; var30 < var8; var30++) {
            double var31 = var2 + var30 * var11 + this.xCoord;
            int var33 = (int)var31;
            if (var31 < var33) {
               var33--;
            }

            int var34 = var33 & 0xFF;
            var31 -= var33;
            double var35 = var31 * var31 * var31 * (var31 * (var31 * 6.0 - 15.0) + 10.0);

            for (int var37 = 0; var37 < var10; var37++) {
               double var38 = var6 + var37 * var15 + this.zCoord;
               int var40 = (int)var38;
               if (var38 < var40) {
                  var40--;
               }

               int var41 = var40 & 0xFF;
               var38 -= var40;
               double var42 = var38 * var38 * var38 * (var38 * (var38 * 6.0 - 15.0) + 10.0);
               int var19 = this.permutations[var34] + 0;
               int var20 = this.permutations[var19] + var41;
               int var21 = this.permutations[var34 + 1] + 0;
               int var22 = this.permutations[var21] + var41;
               double var23 = this.lerp(
                  var35, this.func_76309_a(this.permutations[var20], var31, var38), this.grad(this.permutations[var22], var31 - 1.0, 0.0, var38)
               );
               double var25 = this.lerp(
                  var35,
                  this.grad(this.permutations[var20 + 1], var31, 0.0, var38 - 1.0),
                  this.grad(this.permutations[var22 + 1], var31 - 1.0, 0.0, var38 - 1.0)
               );
               double var44 = this.lerp(var42, var23, var25);
               int var46 = var27++;
               var1[var46] += var44 * var28;
            }
         }
      } else {
         int var65 = 0;
         double var66 = 1.0 / var17;
         int var67 = -1;
         double var29 = 0.0;
         double var73 = 0.0;
         double var74 = 0.0;
         double var75 = 0.0;

         for (int var76 = 0; var76 < var8; var76++) {
            double var78 = var2 + var76 * var11 + this.xCoord;
            int var80 = (int)var78;
            if (var78 < var80) {
               var80--;
            }

            int var81 = var80 & 0xFF;
            var78 -= var80;
            double var82 = var78 * var78 * var78 * (var78 * (var78 * 6.0 - 15.0) + 10.0);

            for (int var83 = 0; var83 < var10; var83++) {
               double var45 = var6 + var83 * var15 + this.zCoord;
               int var47 = (int)var45;
               if (var45 < var47) {
                  var47--;
               }

               int var48 = var47 & 0xFF;
               var45 -= var47;
               double var49 = var45 * var45 * var45 * (var45 * (var45 * 6.0 - 15.0) + 10.0);

               for (int var51 = 0; var51 < var9; var51++) {
                  double var52 = var4 + var51 * var13 + this.yCoord;
                  int var54 = (int)var52;
                  if (var52 < var54) {
                     var54--;
                  }

                  int var55 = var54 & 0xFF;
                  var52 -= var54;
                  double var56 = var52 * var52 * var52 * (var52 * (var52 * 6.0 - 15.0) + 10.0);
                  if (var51 == 0 || var55 != var67) {
                     var67 = var55;
                     int var68 = this.permutations[var81] + var55;
                     int var24 = this.permutations[var68] + var48;
                     int var69 = this.permutations[var68 + 1] + var48;
                     int var26 = this.permutations[var81 + 1] + var55;
                     int var70 = this.permutations[var26] + var48;
                     int var71 = this.permutations[var26 + 1] + var48;
                     var29 = this.lerp(
                        var82, this.grad(this.permutations[var24], var78, var52, var45), this.grad(this.permutations[var70], var78 - 1.0, var52, var45)
                     );
                     var73 = this.lerp(
                        var82,
                        this.grad(this.permutations[var69], var78, var52 - 1.0, var45),
                        this.grad(this.permutations[var71], var78 - 1.0, var52 - 1.0, var45)
                     );
                     var74 = this.lerp(
                        var82,
                        this.grad(this.permutations[var24 + 1], var78, var52, var45 - 1.0),
                        this.grad(this.permutations[var70 + 1], var78 - 1.0, var52, var45 - 1.0)
                     );
                     var75 = this.lerp(
                        var82,
                        this.grad(this.permutations[var69 + 1], var78, var52 - 1.0, var45 - 1.0),
                        this.grad(this.permutations[var71 + 1], var78 - 1.0, var52 - 1.0, var45 - 1.0)
                     );
                  }

                  double var58 = this.lerp(var56, var29, var73);
                  double var60 = this.lerp(var56, var74, var75);
                  double var62 = this.lerp(var49, var58, var60);
                  int var64 = var65++;
                  var1[var64] += var62 * var66;
               }
            }
         }
      }
   }
}
