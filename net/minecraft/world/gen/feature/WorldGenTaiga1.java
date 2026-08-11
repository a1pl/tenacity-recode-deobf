package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenTaiga1 extends WorldGenAbstractTree {
    private static final IBlockState field_181636_a = Blocks.log
        .getDefaultState()
        .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.SPRUCE);
    private static final IBlockState field_181637_b = Blocks.leaves
        .getDefaultState()
        .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.SPRUCE)
        .withProperty(BlockLeaves.CHECK_DECAY, false);

    public WorldGenTaiga1() {
        super(false);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(5) + 7;
        int var5 = var4 - par1.nextInt(2) - 3;
        int var6 = var4 - var5;
        int var7 = 1 + par1.nextInt(var6 + 1);
        boolean var8 = true;
        if (par2.getY() >= 1 && par2.getY() + var4 + 1 <= 256) {
            for (int var9 = par2.getY(); var9 <= par2.getY() + 1 + var4 && var8; var9++) {
                int var10 = 1;
                if (var9 - par2.getY() < var5) {
                    var10 = 0;
                } else {
                    var10 = var7;
                }

                BlockPos.MutableBlockPos var11 = new BlockPos.MutableBlockPos();

                for (int var12 = par2.getX() - var10; var12 <= par2.getX() + var10 && var8; var12++) {
                    for (int var13 = par2.getZ() - var10; var13 <= par2.getZ() + var10 && var8; var13++) {
                        if (var9 < 0 || var9 >= 256) {
                            var8 = false;
                        } else if (!this.func_150523_a(par0.getBlockState(var11.set(var12, var9, var13)).getBlock())) {
                            var8 = false;
                        }
                    }
                }
            }

            if (!var8) {
                return false;
            }

            Block var17 = par0.getBlockState(par2.down()).getBlock();
            if ((var17 == Blocks.grass || var17 == Blocks.dirt) && par2.getY() < 256 - var4 - 1) {
                this.func_175921_a(par0, par2.down());
                int var19 = 0;

                for (int var20 = par2.getY() + var4; var20 >= par2.getY() + var5; var20--) {
                    for (int var22 = par2.getX() - var19; var22 <= par2.getX() + var19; var22++) {
                        int var24 = var22 - par2.getX();

                        for (int var14 = par2.getZ() - var19; var14 <= par2.getZ() + var19; var14++) {
                            int var15 = var14 - par2.getZ();
                            if (Math.abs(var24) != var19 || Math.abs(var15) != var19 || var19 <= 0) {
                                BlockPos var16 = new BlockPos(var22, var20, var14);
                                if (!par0.getBlockState(var16).getBlock().isFullBlock()) {
                                    this.setBlockAndNotifyAdequately(par0, var16, field_181637_b);
                                }
                            }
                        }
                    }

                    if (var19 >= 1 && var20 == par2.getY() + var5 + 1) {
                        var19--;
                    } else if (var19 < var7) {
                        var19++;
                    }
                }

                for (int var21 = 0; var21 < var4 - 1; var21++) {
                    Block var23 = par0.getBlockState(par2.up(var21)).getBlock();
                    if (var23.getMaterial() == Material.air || var23.getMaterial() == Material.leaves) {
                        this.setBlockAndNotifyAdequately(par0, par2.up(var21), field_181636_a);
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
