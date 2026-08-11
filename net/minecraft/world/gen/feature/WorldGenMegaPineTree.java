package net.minecraft.world.gen.feature;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockOldLog;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class WorldGenMegaPineTree extends WorldGenHugeTrees {
    private static final IBlockState field_181633_e = Blocks.log
        .getDefaultState()
        .withProperty(BlockOldLog.VARIANT, BlockPlanks.EnumType.SPRUCE);
    private static final IBlockState field_181634_f = Blocks.leaves
        .getDefaultState()
        .withProperty(BlockOldLeaf.VARIANT, BlockPlanks.EnumType.SPRUCE)
        .withProperty(BlockLeaves.CHECK_DECAY, false);
    private static final IBlockState field_181635_g = Blocks.dirt
        .getDefaultState()
        .withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.PODZOL);
    private boolean useBaseHeight;

    public WorldGenMegaPineTree(boolean par0, boolean par1) {
        super(par0, 13, 15, field_181633_e, field_181634_f);
        this.useBaseHeight = par1;
    }

    @Override
    public boolean generate(World par0, Random par1, BlockPos par2) {
        int var4 = this.func_150533_a(par1);
        if (!this.func_175929_a(par0, par1, par2, var4)) {
            return false;
        }

        this.func_150541_c(par0, par2.getX(), par2.getZ(), par2.getY() + var4, 0, par1);

        for (int var5 = 0; var5 < var4; var5++) {
            Block var6 = par0.getBlockState(par2.up(var5)).getBlock();
            if (var6.getMaterial() == Material.air || var6.getMaterial() == Material.leaves) {
                this.setBlockAndNotifyAdequately(par0, par2.up(var5), this.woodMetadata);
            }

            if (var5 < var4 - 1) {
                var6 = par0.getBlockState(par2.add(1, var5, 0)).getBlock();
                if (var6.getMaterial() == Material.air || var6.getMaterial() == Material.leaves) {
                    this.setBlockAndNotifyAdequately(par0, par2.add(1, var5, 0), this.woodMetadata);
                }

                var6 = par0.getBlockState(par2.add(1, var5, 1)).getBlock();
                if (var6.getMaterial() == Material.air || var6.getMaterial() == Material.leaves) {
                    this.setBlockAndNotifyAdequately(par0, par2.add(1, var5, 1), this.woodMetadata);
                }

                var6 = par0.getBlockState(par2.add(0, var5, 1)).getBlock();
                if (var6.getMaterial() == Material.air || var6.getMaterial() == Material.leaves) {
                    this.setBlockAndNotifyAdequately(par0, par2.add(0, var5, 1), this.woodMetadata);
                }
            }
        }

        return true;
    }

    private void func_150541_c(World par0, int par1, int par2, int par3, int par4, Random par5) {
        int var7 = par5.nextInt(5) + (this.useBaseHeight ? this.baseHeight : 3);
        int var8 = 0;

        for (int var9 = par3 - var7; var9 <= par3; var9++) {
            int var10 = par3 - var9;
            int var11 = par4 + MathHelper.floor_float((float)var10 / var7 * 3.5F);
            this.func_175925_a(
                par0, new BlockPos(par1, var9, par2), var11 + (var10 > 0 && var11 == var8 && (var9 & 1) == 0 ? 1 : 0)
            );
            var8 = var11;
        }
    }

    @Override
    public void func_180711_a(World par0, Random par1, BlockPos par2) {
        this.func_175933_b(par0, par2.west().north());
        this.func_175933_b(par0, par2.east(2).north());
        this.func_175933_b(par0, par2.west().south(2));
        this.func_175933_b(par0, par2.east(2).south(2));

        for (int var4 = 0; var4 < 5; var4++) {
            int var5 = par1.nextInt(64);
            int var6 = var5 % 8;
            int var7 = var5 / 8;
            if (var6 == 0 || var6 == 7 || var7 == 0 || var7 == 7) {
                this.func_175933_b(par0, par2.add(-3 + var6, 0, -3 + var7));
            }
        }
    }

    private void func_175933_b(World par0, BlockPos par1) {
        for (int var3 = -2; var3 <= 2; var3++) {
            for (int var4 = -2; var4 <= 2; var4++) {
                if (Math.abs(var3) != 2 || Math.abs(var4) != 2) {
                    this.func_175934_c(par0, par1.add(var3, 0, var4));
                }
            }
        }
    }

    private void func_175934_c(World par0, BlockPos par1) {
        for (int var3 = 2; var3 >= -3; var3--) {
            BlockPos var4 = par1.up(var3);
            Block var5 = par0.getBlockState(var4).getBlock();
            if (var5 == Blocks.grass || var5 == Blocks.dirt) {
                this.setBlockAndNotifyAdequately(par0, var4, field_181635_g);
                break;
            }

            if (var5.getMaterial() != Material.air && var3 < 0) {
                break;
            }
        }
    }
}
