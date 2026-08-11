package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockDeadBush extends BlockBush {
    protected BlockDeadBush() {
        super(Material.vine);
        float var1 = 0.4F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 0.8F, 0.5F + var1);
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return MapColor.woodColor;
    }

    @Override
    protected boolean canPlaceBlockOn(Block par0) {
        return par0 == Blocks.sand
            || par0 == Blocks.hardened_clay
            || par0 == Blocks.stained_hardened_clay
            || par0 == Blocks.dirt;
    }

    @Override
    public boolean isReplaceable(World par0, BlockPos par1) {
        return true;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (!par0.isRemote
            && par1.getCurrentEquippedItem() != null
            && par1.getCurrentEquippedItem().getItem() == Items.shears) {
            par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
            spawnAsEntity(par0, par2, new ItemStack(Blocks.deadbush, 1, 0));
        } else {
            super.harvestBlock(par0, par1, par2, par3, par4);
        }
    }
}
