package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemSeeds extends Item {
    private Block crops;
    private Block soilBlockID;

    public ItemSeeds(Block par0, Block par1) {
        this.crops = par0;
        this.soilBlockID = par1;
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }

    @Override
    public boolean onItemUse(
        ItemStack par0,
        EntityPlayer par1,
        World par2,
        BlockPos par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        if (par4 != EnumFacing.UP) {
            return false;
        } else if (!par1.canPlayerEdit(par3.offset(par4), par4, par0)) {
            return false;
        } else if (par2.getBlockState(par3).getBlock() == this.soilBlockID && par2.isAirBlock(par3.up())) {
            par2.setBlockState(par3.up(), this.crops.getDefaultState());
            par0.stackSize--;
            return true;
        } else {
            return false;
        }
    }
}
