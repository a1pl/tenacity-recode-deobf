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

public class WorldGenTaiga2 extends WorldGenAbstractTree {
    private static final IBlockState field_181645_a = Blocks.log
        .getDefaultState()
        .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.SPRUCE);
    private static final IBlockState field_181646_b = Blocks.leaves
        .getDefaultState()
        .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.SPRUCE)
        .withProperty(BlockLeaves.CHECK_DECAY, false);

    public WorldGenTaiga2(boolean par0) {
        super(par0);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(4) + 6;
        int var5 = 1 + par1.nextInt(2);
        int var6 = var4 - var5;
        int var7 = 2 + par1.nextInt(2);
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
                        if (var9 >= 0 && var9 < 256) {
                            Block var14 = par0.getBlockState(var11.set(var12, var9, var13)).getBlock();
                            if (var14.getMaterial() != Material.air && var14.getMaterial() != Material.leaves) {
                                var8 = false;
                            }
                        } else {
                            var8 = false;
                        }
                    }
                }
            }

            if (!var8) {
                return false;
            }

            Block var20 = par0.getBlockState(par2.down()).getBlock();
            if ((var20 == Blocks.grass || var20 == Blocks.dirt || var20 == Blocks.farmland)
                && par2.getY() < 256 - var4 - 1) {
                this.func_175921_a(par0, par2.down());
                int var22 = par1.nextInt(2);
                int var23 = 1;
                byte var24 = 0;

                for (int var25 = 0; var25 <= var6; var25++) {
                    int var27 = par2.getY() + var4 - var25;

                    for (int var15 = par2.getX() - var22; var15 <= par2.getX() + var22; var15++) {
                        int var16 = var15 - par2.getX();

                        for (int var17 = par2.getZ() - var22; var17 <= par2.getZ() + var22; var17++) {
                            int var18 = var17 - par2.getZ();
                            if (Math.abs(var16) != var22 || Math.abs(var18) != var22 || var22 <= 0) {
                                BlockPos var19 = new BlockPos(var15, var27, var17);
                                if (!par0.getBlockState(var19).getBlock().isFullBlock()) {
                                    this.setBlockAndNotifyAdequately(par0, var19, field_181646_b);
                                }
                            }
                        }
                    }

                    if (var22 >= var23) {
                        var22 = var24;
                        var24 = 1;
                        if (++var23 > var7) {
                            var23 = var7;
                        }
                    } else {
                        var22++;
                    }
                }

                int var26 = par1.nextInt(3);

                for (int var28 = 0; var28 < var4 - var26; var28++) {
                    Block var29 = par0.getBlockState(par2.up(var28)).getBlock();
                    if (var29.getMaterial() == Material.air || var29.getMaterial() == Material.leaves) {
                        this.setBlockAndNotifyAdequately(par0, par2.up(var28), field_181645_a);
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
