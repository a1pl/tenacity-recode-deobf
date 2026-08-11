package net.optifine;

import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockMushroom;
import net.minecraft.block.BlockPane;
import net.minecraft.block.BlockRedstoneTorch;
import net.minecraft.block.BlockReed;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockWall;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Blocks;
import net.minecraft.src.Config;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BetterSnow {
    private static IBakedModel modelSnowLayer = null;

    public static void update() {
        modelSnowLayer = Config.getMinecraft()
            .getBlockRendererDispatcher()
            .getBlockModelShapes()
            .getModelForState(Blocks.snow_layer.getDefaultState());
    }

    public static IBakedModel getModelSnowLayer() {
        return modelSnowLayer;
    }

    public static IBlockState getStateSnowLayer() {
        return Blocks.snow_layer.getDefaultState();
    }

    public static boolean shouldRender(IBlockAccess par0, IBlockState par1, BlockPos par2) {
        Block var3 = par1.getBlock();
        return !checkBlock(var3, par1) ? false : hasSnowNeighbours(par0, par2);
    }

    private static boolean hasSnowNeighbours(IBlockAccess par0, BlockPos par1) {
        Block var2 = Blocks.snow_layer;
        return par0.getBlockState(par1.north()).getBlock() != var2
                && par0.getBlockState(par1.south()).getBlock() != var2
                && par0.getBlockState(par1.west()).getBlock() != var2
                && par0.getBlockState(par1.east()).getBlock() != var2
            ? false
            : par0.getBlockState(par1.down()).getBlock().isOpaqueCube();
    }

    private static boolean checkBlock(Block par0, IBlockState par1) {
        if (par0.isFullCube()) {
            return false;
        }

        if (par0.isOpaqueCube()) {
            return false;
        }

        if (par0 instanceof BlockSnow) {
            return false;
        }

        if (!(par0 instanceof BlockBush)
            || !(par0 instanceof BlockDoublePlant)
                && !(par0 instanceof BlockFlower)
                && !(par0 instanceof BlockMushroom)
                && !(par0 instanceof BlockSapling)
                && !(par0 instanceof BlockTallGrass)) {
            if (par0 instanceof BlockFence
                || par0 instanceof BlockFenceGate
                || par0 instanceof BlockFlowerPot
                || par0 instanceof BlockPane
                || par0 instanceof BlockReed
                || par0 instanceof BlockWall) {
                return true;
            }

            if (par0 instanceof BlockRedstoneTorch && par1.getValue(BlockTorch.FACING) == EnumFacing.UP) {
                return true;
            }

            if (par0 instanceof BlockLever) {
                Comparable var2 = par1.getValue(BlockLever.FACING);
                if (var2 == BlockLever.EnumOrientation.UP_X || var2 == BlockLever.EnumOrientation.UP_Z) {
                    return true;
                }
            }

            return false;
        } else {
            return true;
        }
    }
}
