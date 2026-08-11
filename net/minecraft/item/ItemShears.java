package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ItemShears extends Item {
    public ItemShears() {
        this.setMaxStackSize(1);
        this.setMaxDamage(238);
        this.setCreativeTab(CreativeTabs.tabTools);
    }

    @Override
    public boolean onBlockDestroyed(ItemStack par0, World par1, Block par2, BlockPos par3, EntityLivingBase par4) {
        if (par2.getMaterial() != Material.leaves
            && par2 != Blocks.web
            && par2 != Blocks.tallgrass
            && par2 != Blocks.vine
            && par2 != Blocks.tripwire
            && par2 != Blocks.wool) {
            return super.onBlockDestroyed(par0, par1, par2, par3, par4);
        }

        par0.damageItem(1, par4);
        return true;
    }

    @Override
    public boolean canHarvestBlock(Block par0) {
        return par0 == Blocks.web || par0 == Blocks.redstone_wire || par0 == Blocks.tripwire;
    }

    @Override
    public float getStrVsBlock(ItemStack par0, Block par1) {
        return par1 != Blocks.web && par1.getMaterial() != Material.leaves
            ? (par1 == Blocks.wool ? 5.0F : super.getStrVsBlock(par0, par1))
            : 15.0F;
    }
}
