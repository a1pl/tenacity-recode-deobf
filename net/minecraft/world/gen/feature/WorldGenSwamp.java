package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class WorldGenSwamp extends WorldGenAbstractTree {
    private static final IBlockState field_181648_a = Blocks.log
        .getDefaultState()
        .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.OAK);
    private static final IBlockState field_181649_b = Blocks.leaves
        .getDefaultState()
        .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.OAK)
        .withProperty(BlockOldLeaf.CHECK_DECAY, false);

    public WorldGenSwamp() {
        super(false);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(4) + 5;

        while (par0.getBlockState(par2.down()).getBlock().getMaterial() == Material.water) {
            par2 = par2.down();
        }

        boolean var5 = true;
        if (par2.getY() >= 1 && par2.getY() + var4 + 1 <= 256) {
            for (int var6 = par2.getY(); var6 <= par2.getY() + 1 + var4; var6++) {
                byte var7 = 1;
                if (var6 == par2.getY()) {
                    var7 = 0;
                }

                if (var6 >= par2.getY() + 1 + var4 - 2) {
                    var7 = 3;
                }

                BlockPos.MutableBlockPos var8 = new BlockPos.MutableBlockPos();

                for (int var9 = par2.getX() - var7; var9 <= par2.getX() + var7 && var5; var9++) {
                    for (int var10 = par2.getZ() - var7; var10 <= par2.getZ() + var7 && var5; var10++) {
                        if (var6 >= 0 && var6 < 256) {
                            Block var11 = par0.getBlockState(var8.set(var9, var6, var10)).getBlock();
                            if (var11.getMaterial() != Material.air && var11.getMaterial() != Material.leaves) {
                                if (var11 != Blocks.water && var11 != Blocks.flowing_water) {
                                    var5 = false;
                                } else if (var6 > par2.getY()) {
                                    var5 = false;
                                }
                            }
                        } else {
                            var5 = false;
                        }
                    }
                }
            }

            if (!var5) {
                return false;
            }

            Block var17 = par0.getBlockState(par2.down()).getBlock();
            if ((var17 == Blocks.grass || var17 == Blocks.dirt) && par2.getY() < 256 - var4 - 1) {
                this.func_175921_a(par0, par2.down());

                for (int var18 = par2.getY() - 3 + var4; var18 <= par2.getY() + var4; var18++) {
                    int var21 = var18 - (par2.getY() + var4);
                    int var24 = 2 - var21 / 2;

                    for (int var26 = par2.getX() - var24; var26 <= par2.getX() + var24; var26++) {
                        int var28 = var26 - par2.getX();

                        for (int var12 = par2.getZ() - var24; var12 <= par2.getZ() + var24; var12++) {
                            int var13 = var12 - par2.getZ();
                            if (Math.abs(var28) != var24
                                || Math.abs(var13) != var24
                                || par1.nextInt(2) != 0 && var21 != 0) {
                                BlockPos var14 = new BlockPos(var26, var18, var12);
                                if (!par0.getBlockState(var14).getBlock().isFullBlock()) {
                                    this.setBlockAndNotifyAdequately(par0, var14, field_181649_b);
                                }
                            }
                        }
                    }
                }

                for (int var19 = 0; var19 < var4; var19++) {
                    Block var22 = par0.getBlockState(par2.up(var19)).getBlock();
                    if (var22.getMaterial() == Material.air
                        || var22.getMaterial() == Material.leaves
                        || var22 == Blocks.flowing_water
                        || var22 == Blocks.water) {
                        this.setBlockAndNotifyAdequately(par0, par2.up(var19), field_181648_a);
                    }
                }

                for (int var20 = par2.getY() - 3 + var4; var20 <= par2.getY() + var4; var20++) {
                    int var23 = var20 - (par2.getY() + var4);
                    int var25 = 2 - var23 / 2;
                    BlockPos.MutableBlockPos var27 = new BlockPos.MutableBlockPos();

                    for (int var29 = par2.getX() - var25; var29 <= par2.getX() + var25; var29++) {
                        for (int var30 = par2.getZ() - var25; var30 <= par2.getZ() + var25; var30++) {
                            var27.set(var29, var20, var30);
                            if (par0.getBlockState(var27).getBlock().getMaterial() == Material.leaves) {
                                BlockPos var31 = var27.west();
                                BlockPos var32 = var27.east();
                                BlockPos var15 = var27.north();
                                BlockPos var16 = var27.south();
                                if (par1.nextInt(4) == 0
                                    && par0.getBlockState(var31).getBlock().getMaterial() == Material.air) {
                                    this.func_181647_a(par0, var31, BlockVine.EAST);
                                }

                                if (par1.nextInt(4) == 0
                                    && par0.getBlockState(var32).getBlock().getMaterial() == Material.air) {
                                    this.func_181647_a(par0, var32, BlockVine.WEST);
                                }

                                if (par1.nextInt(4) == 0
                                    && par0.getBlockState(var15).getBlock().getMaterial() == Material.air) {
                                    this.func_181647_a(par0, var15, BlockVine.SOUTH);
                                }

                                if (par1.nextInt(4) == 0
                                    && par0.getBlockState(var16).getBlock().getMaterial() == Material.air) {
                                    this.func_181647_a(par0, var16, BlockVine.NORTH);
                                }
                            }
                        }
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

    private void func_181647_a(World par0, BlockPos par1, PropertyBool par2) {
        IBlockState var4 = Blocks.vine.getDefaultState().withProperty(par2, true);
        this.setBlockAndNotifyAdequately(par0, par1, var4);
        int var5 = 4;

        for (BlockPos var6 = par1.down();
            par0.getBlockState(var6).getBlock().getMaterial() == Material.air && var5 > 0;
            var5--
        ) {
            this.setBlockAndNotifyAdequately(par0, var6, var4);
            var6 = var6.down();
        }
    }
}
