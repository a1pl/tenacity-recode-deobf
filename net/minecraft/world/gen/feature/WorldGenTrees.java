package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCocoa;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockVine;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class WorldGenTrees extends WorldGenAbstractTree {
    private static final IBlockState field_181653_a = Blocks.log
        .getDefaultState()
        .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.OAK);
    private static final IBlockState field_181654_b = Blocks.leaves
        .getDefaultState()
        .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.OAK)
        .withProperty(BlockLeaves.CHECK_DECAY, false);
    private final int minTreeHeight;
    private final boolean vinesGrow;
    private final IBlockState metaWood;
    private final IBlockState metaLeaves;

    public WorldGenTrees(boolean par0) {
        this(par0, 4, field_181653_a, field_181654_b, false);
    }

    public WorldGenTrees(boolean par0, int par1, IBlockState par2, IBlockState par3, boolean par4) {
        super(par0);
        this.minTreeHeight = par1;
        this.metaWood = par2;
        this.metaLeaves = par3;
        this.vinesGrow = par4;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(3) + this.minTreeHeight;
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

            Block var19 = par0.getBlockState(par2.down()).getBlock();
            if ((var19 == Blocks.grass || var19 == Blocks.dirt || var19 == Blocks.farmland)
                && par2.getY() < 256 - var4 - 1) {
                this.func_175921_a(par0, par2.down());
                byte var20 = 3;
                byte var21 = 0;

                for (int var22 = par2.getY() - var20 + var4; var22 <= par2.getY() + var4; var22++) {
                    int var26 = var22 - (par2.getY() + var4);
                    int var11 = var21 + 1 - var26 / 2;

                    for (int var12 = par2.getX() - var11; var12 <= par2.getX() + var11; var12++) {
                        int var13 = var12 - par2.getX();

                        for (int var14 = par2.getZ() - var11; var14 <= par2.getZ() + var11; var14++) {
                            int var15 = var14 - par2.getZ();
                            if (Math.abs(var13) != var11
                                || Math.abs(var15) != var11
                                || par1.nextInt(2) != 0 && var26 != 0) {
                                BlockPos var16 = new BlockPos(var12, var22, var14);
                                Block var17 = par0.getBlockState(var16).getBlock();
                                if (var17.getMaterial() == Material.air
                                    || var17.getMaterial() == Material.leaves
                                    || var17.getMaterial() == Material.vine) {
                                    this.setBlockAndNotifyAdequately(par0, var16, this.metaLeaves);
                                }
                            }
                        }
                    }
                }

                for (int var23 = 0; var23 < var4; var23++) {
                    Block var27 = par0.getBlockState(par2.up(var23)).getBlock();
                    if (var27.getMaterial() == Material.air
                        || var27.getMaterial() == Material.leaves
                        || var27.getMaterial() == Material.vine) {
                        this.setBlockAndNotifyAdequately(par0, par2.up(var23), this.metaWood);
                        if (this.vinesGrow && var23 > 0) {
                            if (par1.nextInt(3) > 0 && par0.isAirBlock(par2.add(-1, var23, 0))) {
                                this.func_181651_a(par0, par2.add(-1, var23, 0), BlockVine.EAST);
                            }

                            if (par1.nextInt(3) > 0 && par0.isAirBlock(par2.add(1, var23, 0))) {
                                this.func_181651_a(par0, par2.add(1, var23, 0), BlockVine.WEST);
                            }

                            if (par1.nextInt(3) > 0 && par0.isAirBlock(par2.add(0, var23, -1))) {
                                this.func_181651_a(par0, par2.add(0, var23, -1), BlockVine.SOUTH);
                            }

                            if (par1.nextInt(3) > 0 && par0.isAirBlock(par2.add(0, var23, 1))) {
                                this.func_181651_a(par0, par2.add(0, var23, 1), BlockVine.NORTH);
                            }
                        }
                    }
                }

                if (this.vinesGrow) {
                    for (int var24 = par2.getY() - 3 + var4; var24 <= par2.getY() + var4; var24++) {
                        int var28 = var24 - (par2.getY() + var4);
                        int var30 = 2 - var28 / 2;
                        BlockPos.MutableBlockPos var32 = new BlockPos.MutableBlockPos();

                        for (int var34 = par2.getX() - var30; var34 <= par2.getX() + var30; var34++) {
                            for (int var35 = par2.getZ() - var30; var35 <= par2.getZ() + var30; var35++) {
                                var32.set(var34, var24, var35);
                                if (par0.getBlockState(var32).getBlock().getMaterial() == Material.leaves) {
                                    BlockPos var36 = var32.west();
                                    BlockPos var37 = var32.east();
                                    BlockPos var38 = var32.north();
                                    BlockPos var18 = var32.south();
                                    if (par1.nextInt(4) == 0
                                        && par0.getBlockState(var36).getBlock().getMaterial() == Material.air) {
                                        this.func_181650_b(par0, var36, BlockVine.EAST);
                                    }

                                    if (par1.nextInt(4) == 0
                                        && par0.getBlockState(var37).getBlock().getMaterial() == Material.air) {
                                        this.func_181650_b(par0, var37, BlockVine.WEST);
                                    }

                                    if (par1.nextInt(4) == 0
                                        && par0.getBlockState(var38).getBlock().getMaterial() == Material.air) {
                                        this.func_181650_b(par0, var38, BlockVine.SOUTH);
                                    }

                                    if (par1.nextInt(4) == 0
                                        && par0.getBlockState(var18).getBlock().getMaterial() == Material.air) {
                                        this.func_181650_b(par0, var18, BlockVine.NORTH);
                                    }
                                }
                            }
                        }
                    }

                    if (par1.nextInt(5) == 0 && var4 > 5) {
                        for (int var25 = 0; var25 < 2; var25++) {
                            for (EnumFacing var31 : EnumFacing.Plane.HORIZONTAL) {
                                if (par1.nextInt(4 - var25) == 0) {
                                    EnumFacing var33 = var31.getOpposite();
                                    this.func_181652_a(
                                        par0,
                                        par1.nextInt(3),
                                        par2.add(var33.getFrontOffsetX(), var4 - 5 + var25, var33.getFrontOffsetZ()),
                                        var31
                                    );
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

    private void func_181652_a(World par0, int par1, BlockPos par2, EnumFacing par3) {
        this.setBlockAndNotifyAdequately(
            par0,
            par2,
            Blocks.cocoa.getDefaultState().withProperty(BlockCocoa.AGE, par1).withProperty(BlockCocoa.FACING, par3)
        );
    }

    private void func_181651_a(World par0, BlockPos par1, PropertyBool par2) {
        this.setBlockAndNotifyAdequately(par0, par1, Blocks.vine.getDefaultState().withProperty(par2, true));
    }

    private void func_181650_b(World par0, BlockPos par1, PropertyBool par2) {
        this.func_181651_a(par0, par1, par2);
        int var4 = 4;

        for (BlockPos var5 = par1.down();
            par0.getBlockState(var5).getBlock().getMaterial() == Material.air && var4 > 0;
            var4--
        ) {
            this.func_181651_a(par0, var5, par2);
            var5 = var5.down();
        }
    }
}
