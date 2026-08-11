package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockRedstoneLight extends Block {
    private final boolean isOn;

    public BlockRedstoneLight(boolean par0) {
        super(Material.redstoneLight);
        this.isOn = par0;
        if (par0) {
            this.setLightLevel(1.0F);
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            if (this.isOn && !par0.isBlockPowered(par1)) {
                par0.setBlockState(par1, Blocks.redstone_lamp.getDefaultState(), 2);
            } else if (!this.isOn && par0.isBlockPowered(par1)) {
                par0.setBlockState(par1, Blocks.lit_redstone_lamp.getDefaultState(), 2);
            }
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            if (this.isOn && !par0.isBlockPowered(par1)) {
                par0.scheduleUpdate(par1, this, 4);
            } else if (!this.isOn && par0.isBlockPowered(par1)) {
                par0.setBlockState(par1, Blocks.lit_redstone_lamp.getDefaultState(), 2);
            }
        }
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote && this.isOn && !par0.isBlockPowered(par1)) {
            par0.setBlockState(par1, Blocks.redstone_lamp.getDefaultState(), 2);
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.redstone_lamp);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.redstone_lamp);
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        return new ItemStack(Blocks.redstone_lamp);
    }
}
