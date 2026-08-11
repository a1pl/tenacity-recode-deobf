package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenIceSpike extends WorldGenerator {
    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        while (par0.isAirBlock(par2) && par2.getY() > 2) {
            par2 = par2.down();
        }

        if (par0.getBlockState(par2).getBlock() != Blocks.snow) {
            return false;
        }

        par2 = par2.up(par1.nextInt(4));
        int var4 = par1.nextInt(4) + 7;
        int var5 = var4 / 4 + par1.nextInt(2);
        if (var5 > 1 && par1.nextInt(60) == 0) {
            par2 = par2.up(10 + par1.nextInt(30));
        }

        for (int var6 = 0; var6 < var4; var6++) {
            float var7 = (1.0F - (float)var6 / var4) * var5;
            int var8 = MathHelper.ceiling_float_int(var7);

            for (int var9 = -var8; var9 <= var8; var9++) {
                float var10 = MathHelper.abs_int(var9) - 0.25F;

                for (int var11 = -var8; var11 <= var8; var11++) {
                    float var12 = MathHelper.abs_int(var11) - 0.25F;
                    if ((var9 == 0 && var11 == 0 || var10 * var10 + var12 * var12 <= var7 * var7)
                        && (
                            var9 != -var8 && var9 != var8 && var11 != -var8 && var11 != var8
                                || par1.nextFloat() <= 0.75F
                        )) {
                        Block var13 = par0.getBlockState(par2.add(var9, var6, var11)).getBlock();
                        if (var13.getMaterial() == Material.air
                            || var13 == Blocks.dirt
                            || var13 == Blocks.snow
                            || var13 == Blocks.ice) {
                            this.setBlockAndNotifyAdequately(
                                par0, par2.add(var9, var6, var11), Blocks.packed_ice.getDefaultState()
                            );
                        }

                        if (var6 != 0 && var8 > 1) {
                            var13 = par0.getBlockState(par2.add(var9, -var6, var11)).getBlock();
                            if (var13.getMaterial() == Material.air
                                || var13 == Blocks.dirt
                                || var13 == Blocks.snow
                                || var13 == Blocks.ice) {
                                this.setBlockAndNotifyAdequately(
                                    par0, par2.add(var9, -var6, var11), Blocks.packed_ice.getDefaultState()
                                );
                            }
                        }
                    }
                }
            }
        }

        int var15 = var5 - 1;
        if (var15 < 0) {
            var15 = 0;
        } else if (var15 > 1) {
            var15 = 1;
        }

        for (int var16 = -var15; var16 <= var15; var16++) {
            for (int var17 = -var15; var17 <= var15; var17++) {
                BlockPos var18 = par2.add(var16, -1, var17);
                int var19 = 50;
                if (Math.abs(var16) == 1 && Math.abs(var17) == 1) {
                    var19 = par1.nextInt(5);
                }

                while (var18.getY() > 50) {
                    Block var20 = par0.getBlockState(var18).getBlock();
                    if (var20.getMaterial() != Material.air
                        && var20 != Blocks.dirt
                        && var20 != Blocks.snow
                        && var20 != Blocks.ice
                        && var20 != Blocks.packed_ice) {
                        break;
                    }

                    this.setBlockAndNotifyAdequately(par0, var18, Blocks.packed_ice.getDefaultState());
                    var18 = var18.down();
                    if (--var19 <= 0) {
                        var18 = var18.down(par1.nextInt(5) + 1);
                        var19 = par1.nextInt(5);
                    }
                }
            }
        }

        return true;
    }
}
