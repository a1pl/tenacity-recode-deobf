package net.minecraft.item;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemFireball extends Item {
    public ItemFireball() {
        this.setCreativeTab(CreativeTabs.tabMisc);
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
        if (par2.isRemote) {
            return true;
        }

        par3 = par3.offset(par4);
        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (par2.getBlockState(par3).getBlock().getMaterial() == Material.air) {
            par2.playSoundEffect(
                par3.getX() + 0.5,
                par3.getY() + 0.5,
                par3.getZ() + 0.5,
                "item.fireCharge.use",
                1.0F,
                (itemRand.nextFloat() - itemRand.nextFloat()) * 0.2F + 1.0F
            );
            par2.setBlockState(par3, Blocks.fire.getDefaultState());
        }

        if (!par1.capabilities.isCreativeMode) {
            par0.stackSize--;
        }

        return true;
    }
}
