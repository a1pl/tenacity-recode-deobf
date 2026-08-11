package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockMobSpawner extends BlockContainer {
    protected BlockMobSpawner() {
        super(Material.rock);
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityMobSpawner();
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        super.dropBlockAsItemWithChance(par0, par1, par2, par3, par4);
        int var6 = 15 + par0.rand.nextInt(15) + par0.rand.nextInt(15);
        this.dropXpOnBlockBreak(par0, par1, var6);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return null;
    }
}
