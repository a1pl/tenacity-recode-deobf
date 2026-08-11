package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class WorldGenSavannaTree extends WorldGenAbstractTree {
    private static final IBlockState field_181643_a = Blocks.log2
        .getDefaultState()
        .withProperty(BlockNewLog.VARIANT, BlockPlanks.EnumType.ACACIA);
    private static final IBlockState field_181644_b = Blocks.leaves2
        .getDefaultState()
        .withProperty(BlockNewLeaf.VARIANT, BlockPlanks.EnumType.ACACIA)
        .withProperty(BlockLeaves.CHECK_DECAY, false);

    public WorldGenSavannaTree(boolean par0) {
        super(par0);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(3) + par1.nextInt(3) + 5;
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

            Block var21 = par0.getBlockState(par2.down()).getBlock();
            if ((var21 == Blocks.grass || var21 == Blocks.dirt) && par2.getY() < 256 - var4 - 1) {
                this.func_175921_a(par0, par2.down());
                EnumFacing var22 = EnumFacing.Plane.HORIZONTAL.random(par1);
                int var23 = var4 - par1.nextInt(4) - 1;
                int var24 = 3 - par1.nextInt(3);
                int var25 = par2.getX();
                int var11 = par2.getZ();
                int var12 = 0;

                for (int var13 = 0; var13 < var4; var13++) {
                    int var14 = par2.getY() + var13;
                    if (var13 >= var23 && var24 > 0) {
                        var25 += var22.getFrontOffsetX();
                        var11 += var22.getFrontOffsetZ();
                        var24--;
                    }

                    BlockPos var15 = new BlockPos(var25, var14, var11);
                    Material var16 = par0.getBlockState(var15).getBlock().getMaterial();
                    if (var16 == Material.air || var16 == Material.leaves) {
                        this.func_181642_b(par0, var15);
                        var12 = var14;
                    }
                }

                BlockPos var29 = new BlockPos(var25, var12, var11);

                for (int var31 = -3; var31 <= 3; var31++) {
                    for (int var34 = -3; var34 <= 3; var34++) {
                        if (Math.abs(var31) != 3 || Math.abs(var34) != 3) {
                            this.func_175924_b(par0, var29.add(var31, 0, var34));
                        }
                    }
                }

                var29 = var29.up();

                for (int var32 = -1; var32 <= 1; var32++) {
                    for (int var35 = -1; var35 <= 1; var35++) {
                        this.func_175924_b(par0, var29.add(var32, 0, var35));
                    }
                }

                this.func_175924_b(par0, var29.east(2));
                this.func_175924_b(par0, var29.west(2));
                this.func_175924_b(par0, var29.south(2));
                this.func_175924_b(par0, var29.north(2));
                var25 = par2.getX();
                var11 = par2.getZ();
                EnumFacing var33 = EnumFacing.Plane.HORIZONTAL.random(par1);
                if (var33 != var22) {
                    int var36 = var23 - par1.nextInt(2) - 1;
                    int var37 = 1 + par1.nextInt(3);
                    var12 = 0;

                    for (int var17 = var36; var17 < var4 && var37 > 0; var37--) {
                        if (var17 >= 1) {
                            int var18 = par2.getY() + var17;
                            var25 += var33.getFrontOffsetX();
                            var11 += var33.getFrontOffsetZ();
                            BlockPos var19 = new BlockPos(var25, var18, var11);
                            Material var20 = par0.getBlockState(var19).getBlock().getMaterial();
                            if (var20 == Material.air || var20 == Material.leaves) {
                                this.func_181642_b(par0, var19);
                                var12 = var18;
                            }
                        }

                        var17++;
                    }

                    if (var12 > 0) {
                        BlockPos var38 = new BlockPos(var25, var12, var11);

                        for (int var40 = -2; var40 <= 2; var40++) {
                            for (int var42 = -2; var42 <= 2; var42++) {
                                if (Math.abs(var40) != 2 || Math.abs(var42) != 2) {
                                    this.func_175924_b(par0, var38.add(var40, 0, var42));
                                }
                            }
                        }

                        var38 = var38.up();

                        for (int var41 = -1; var41 <= 1; var41++) {
                            for (int var43 = -1; var43 <= 1; var43++) {
                                this.func_175924_b(par0, var38.add(var41, 0, var43));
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

    private void func_181642_b(World par0, BlockPos par1) {
        this.setBlockAndNotifyAdequately(par0, par1, field_181643_a);
    }

    private void func_175924_b(World par0, BlockPos par1) {
        Material var3 = par0.getBlockState(par1).getBlock().getMaterial();
        if (var3 == Material.air || var3 == Material.leaves) {
            this.setBlockAndNotifyAdequately(par0, par1, field_181644_b);
        }
    }
}
