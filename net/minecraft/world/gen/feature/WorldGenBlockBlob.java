package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenBlockBlob extends WorldGenerator {
    private final Block field_150545_a;
    private final int field_150544_b;

    public WorldGenBlockBlob(Block par0, int par1) {
        super(false);
        this.field_150545_a = par0;
        this.field_150544_b = par1;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        while (true) {
            label50: {
                if (par2.getY() > 3) {
                    if (par0.isAirBlock(par2.down())) {
                        break label50;
                    }

                    Block var4 = par0.getBlockState(par2.down()).getBlock();
                    if (var4 != Blocks.grass && var4 != Blocks.dirt && var4 != Blocks.stone) {
                        break label50;
                    }
                }

                if (par2.getY() <= 3) {
                    return false;
                }

                int var12 = this.field_150544_b;

                for (int var5 = 0; var12 >= 0 && var5 < 3; var5++) {
                    int var6 = var12 + par1.nextInt(2);
                    int var7 = var12 + par1.nextInt(2);
                    int var8 = var12 + par1.nextInt(2);
                    float var9 = (var6 + var7 + var8) * 0.333F + 0.5F;

                    for (BlockPos var11 : BlockPos.getAllInBox(
                        par2.add(-var6, -var7, -var8), par2.add(var6, var7, var8)
                    )) {
                        if (var11.distanceSq(par2) <= var9 * var9) {
                            par0.setBlockState(var11, this.field_150545_dev.tenacity.getDefaultState(), 4);
                        }
                    }

                    par2 = par2.add(
                        -(var12 + 1) + par1.nextInt(2 + var12 * 2),
                        0 - par1.nextInt(2),
                        -(var12 + 1) + par1.nextInt(2 + var12 * 2)
                    );
                }

                return true;
            }

            par2 = par2.down();
        }
    }
}
