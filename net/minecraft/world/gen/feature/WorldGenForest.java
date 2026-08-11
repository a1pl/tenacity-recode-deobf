package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenForest extends WorldGenAbstractTree {
    private static final IBlockState field_181629_a = Blocks.log
        .getDefaultState()
        .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.BIRCH);
    private static final IBlockState field_181630_b = Blocks.leaves
        .getDefaultState()
        .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.BIRCH)
        .withProperty(BlockOldLeaf.CHECK_DECAY, false);
    private boolean useExtraRandomHeight;

    public WorldGenForest(boolean par0, boolean par1) {
        super(par0);
        this.useExtraRandomHeight = par1;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(3) + 5;
        if (this.useExtraRandomHeight) {
            var4 += par1.nextInt(7);
        }

        boolean var5 = true;
        if (par2.getY() >= 1 && par2.getY() + var4 + 1 <= 256) {
            for (int var6 = par2.getY(); var6 <= par2.getY() + 1 + var4; var6++) {
                byte var7 = 1;
                if (var6 == par2.getY()) {
                    var7 = 0;
                }

                if (var6 >= par2.getY() + 1 + var4 - 2) {
                    var7 = 2;
                }

                BlockPos.MutableBlockPos var8 = new BlockPos.MutableBlockPos();

                for (int var9 = par2.getX() - var7; var9 <= par2.getX() + var7 && var5; var9++) {
                    for (int var10 = par2.getZ() - var7; var10 <= par2.getZ() + var7 && var5; var10++) {
                        if (var6 < 0 || var6 >= 256) {
                            var5 = false;
                        } else if (!this.func_150523_a(par0.getBlockState(var8.set(var9, var6, var10)).getBlock())) {
                            var5 = false;
                        }
                    }
                }
            }

            if (!var5) {
                return false;
            }

            Block var16 = par0.getBlockState(par2.down()).getBlock();
            if ((var16 == Blocks.grass || var16 == Blocks.dirt || var16 == Blocks.farmland)
                && par2.getY() < 256 - var4 - 1) {
                this.func_175921_a(par0, par2.down());

                for (int var17 = par2.getY() - 3 + var4; var17 <= par2.getY() + var4; var17++) {
                    int var19 = var17 - (par2.getY() + var4);
                    int var21 = 1 - var19 / 2;

                    for (int var22 = par2.getX() - var21; var22 <= par2.getX() + var21; var22++) {
                        int var11 = var22 - par2.getX();

                        for (int var12 = par2.getZ() - var21; var12 <= par2.getZ() + var21; var12++) {
                            int var13 = var12 - par2.getZ();
                            if (Math.abs(var11) != var21
                                || Math.abs(var13) != var21
                                || par1.nextInt(2) != 0 && var19 != 0) {
                                BlockPos var14 = new BlockPos(var22, var17, var12);
                                Block var15 = par0.getBlockState(var14).getBlock();
                                if (var15.getMaterial() == Material.air || var15.getMaterial() == Material.leaves) {
                                    this.setBlockAndNotifyAdequately(par0, var14, field_181630_b);
                                }
                            }
                        }
                    }
                }

                for (int var18 = 0; var18 < var4; var18++) {
                    Block var20 = par0.getBlockState(par2.up(var18)).getBlock();
                    if (var20.getMaterial() == Material.air || var20.getMaterial() == Material.leaves) {
                        this.setBlockAndNotifyAdequately(par0, par2.up(var18), field_181629_a);
                    }
                }

                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
