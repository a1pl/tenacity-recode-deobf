package net.minecraft.item;

import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemFlintAndSteel extends Item {
    public ItemFlintAndSteel() {
        this.maxStackSize = 1;
        this.setMaxDamage(64);
        this.setCreativeTab(CreativeTabs.tabTools);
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
        par3 = par3.offset(par4);
        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (par2.getBlockState(par3).getBlock().getMaterial() == Material.air) {
            par2.playSoundEffect(
                par3.getX() + 0.5,
                par3.getY() + 0.5,
                par3.getZ() + 0.5,
                "fire.ignite",
                1.0F,
                itemRand.nextFloat() * 0.4F + 0.8F
            );
            par2.setBlockState(par3, Blocks.fire.getDefaultState());
        }

        par0.damageItem(1, par1);
        return true;
    }
}
