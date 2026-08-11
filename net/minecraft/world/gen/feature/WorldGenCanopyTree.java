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

public class WorldGenCanopyTree extends WorldGenAbstractTree {
    private static final IBlockState field_181640_a = Blocks.log2
        .getDefaultState()
        .withProperty(BlockNewLog.VARIANT, BlockPlanks.EnumType.DARK_OAK);
    private static final IBlockState field_181641_b = Blocks.leaves2
        .getDefaultState()
        .withProperty(BlockNewLeaf.VARIANT, BlockPlanks.EnumType.DARK_OAK)
        .withProperty(BlockLeaves.CHECK_DECAY, false);

    public WorldGenCanopyTree(boolean par0) {
        super(par0);
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = par1.nextInt(3) + par1.nextInt(2) + 6;
        int var5 = par2.getX();
        int var6 = par2.getY();
        int var7 = par2.getZ();
        if (var6 >= 1 && var6 + var4 + 1 < 256) {
            BlockPos var8 = par2.down();
            Block var9 = par0.getBlockState(var8).getBlock();
            if (var9 != Blocks.grass && var9 != Blocks.dirt) {
                return false;
            }

            if (!this.func_181638_a(par0, par2, var4)) {
                return false;
            }

            this.func_175921_a(par0, var8);
            this.func_175921_a(par0, var8.east());
            this.func_175921_a(par0, var8.south());
            this.func_175921_a(par0, var8.south().east());
            EnumFacing var10 = EnumFacing.Plane.HORIZONTAL.random(par1);
            int var11 = var4 - par1.nextInt(4);
            int var12 = 2 - par1.nextInt(3);
            int var13 = var5;
            int var14 = var7;
            int var15 = var6 + var4 - 1;

            for (int var16 = 0; var16 < var4; var16++) {
                if (var16 >= var11 && var12 > 0) {
                    var13 += var10.getFrontOffsetX();
                    var14 += var10.getFrontOffsetZ();
                    var12--;
                }

                int var17 = var6 + var16;
                BlockPos var18 = new BlockPos(var13, var17, var14);
                Material var19 = par0.getBlockState(var18).getBlock().getMaterial();
                if (var19 == Material.air || var19 == Material.leaves) {
                    this.func_181639_b(par0, var18);
                    this.func_181639_b(par0, var18.east());
                    this.func_181639_b(par0, var18.south());
                    this.func_181639_b(par0, var18.east().south());
                }
            }

            for (int var21 = -2; var21 <= 0; var21++) {
                for (int var24 = -2; var24 <= 0; var24++) {
                    byte var27 = -1;
                    this.func_150526_a(par0, var13 + var21, var15 + var27, var14 + var24);
                    this.func_150526_a(par0, 1 + var13 - var21, var15 + var27, var14 + var24);
                    this.func_150526_a(par0, var13 + var21, var15 + var27, 1 + var14 - var24);
                    this.func_150526_a(par0, 1 + var13 - var21, var15 + var27, 1 + var14 - var24);
                    if ((var21 > -2 || var24 > -1) && (var21 != -1 || var24 != -2)) {
                        var27 = 1;
                        this.func_150526_a(par0, var13 + var21, var15 + var27, var14 + var24);
                        this.func_150526_a(par0, 1 + var13 - var21, var15 + var27, var14 + var24);
                        this.func_150526_a(par0, var13 + var21, var15 + var27, 1 + var14 - var24);
                        this.func_150526_a(par0, 1 + var13 - var21, var15 + var27, 1 + var14 - var24);
                    }
                }
            }

            if (par1.nextBoolean()) {
                this.func_150526_a(par0, var13, var15 + 2, var14);
                this.func_150526_a(par0, var13 + 1, var15 + 2, var14);
                this.func_150526_a(par0, var13 + 1, var15 + 2, var14 + 1);
                this.func_150526_a(par0, var13, var15 + 2, var14 + 1);
            }

            for (int var22 = -3; var22 <= 4; var22++) {
                for (int var25 = -3; var25 <= 4; var25++) {
                    if ((var22 != -3 || var25 != -3)
                        && (var22 != -3 || var25 != 4)
                        && (var22 != 4 || var25 != -3)
                        && (var22 != 4 || var25 != 4)
                        && (Math.abs(var22) < 3 || Math.abs(var25) < 3)) {
                        this.func_150526_a(par0, var13 + var22, var15, var14 + var25);
                    }
                }
            }

            for (int var23 = -1; var23 <= 2; var23++) {
                for (int var26 = -1; var26 <= 2; var26++) {
                    if ((var23 < 0 || var23 > 1 || var26 < 0 || var26 > 1) && par1.nextInt(3) <= 0) {
                        int var29 = par1.nextInt(3) + 2;

                        for (int var30 = 0; var30 < var29; var30++) {
                            this.func_181639_b(par0, new BlockPos(var5 + var23, var15 - var30 - 1, var7 + var26));
                        }

                        for (int var31 = -1; var31 <= 1; var31++) {
                            for (int var20 = -1; var20 <= 1; var20++) {
                                this.func_150526_a(par0, var13 + var23 + var31, var15, var14 + var26 + var20);
                            }
                        }

                        for (int var32 = -2; var32 <= 2; var32++) {
                            for (int var33 = -2; var33 <= 2; var33++) {
                                if (Math.abs(var32) != 2 || Math.abs(var33) != 2) {
                                    this.func_150526_a(par0, var13 + var23 + var32, var15 - 1, var14 + var26 + var33);
                                }
                            }
                        }
                    }
                }
            }

            return true;
        } else {
            return false;
        }
    }

    private boolean func_181638_a(World par0, BlockPos par1, int par2) {
        int var4 = par1.getX();
        int var5 = par1.getY();
        int var6 = par1.getZ();
        BlockPos.MutableBlockPos var7 = new BlockPos.MutableBlockPos();

        for (int var8 = 0; var8 <= par2 + 1; var8++) {
            byte var9 = 1;
            if (var8 == 0) {
                var9 = 0;
            }

            if (var8 >= par2 - 1) {
                var9 = 2;
            }

            for (int var10 = -var9; var10 <= var9; var10++) {
                for (int var11 = -var9; var11 <= var9; var11++) {
                    if (!this.func_150523_a(
                        par0.getBlockState(var7.set(var4 + var10, var5 + var8, var6 + var11)).getBlock()
                    )) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private void func_181639_b(World par0, BlockPos par1) {
        if (this.func_150523_a(par0.getBlockState(par1).getBlock())) {
            this.setBlockAndNotifyAdequately(par0, par1, field_181640_a);
        }
    }

    private void func_150526_a(World par0, int par1, int par2, int par3) {
        BlockPos var5 = new BlockPos(par1, par2, par3);
        Block var6 = par0.getBlockState(var5).getBlock();
        if (var6.getMaterial() == Material.air) {
            this.setBlockAndNotifyAdequately(par0, var5, field_181641_b);
        }
    }
}
