package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemHoe extends Item {
    protected Item.ToolMaterial theToolMaterial;

    public ItemHoe(Item.ToolMaterial par0) {
        this.theToolMaterial = par0;
        this.maxStackSize = 1;
        this.setMaxDamage(par0.getMaxUses());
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
        if (!par1.canPlayerEdit(par3.offset(par4), par4, par0)) {
            return false;
        }

        IBlockState var9 = par2.getBlockState(par3);
        Block var10 = var9.getBlock();
        if (par4 != EnumFacing.DOWN && par2.getBlockState(par3.up()).getBlock().getMaterial() == Material.air) {
            if (var10 == Blocks.grass) {
                return this.useHoe(par0, par1, par2, par3, Blocks.farmland.getDefaultState());
            }

            if (var10 == Blocks.dirt) {
                switch ((BlockDirt.DirtType)var9.getValue(BlockDirt.VARIANT)) {
                    case DIRT:
                        return this.useHoe(par0, par1, par2, par3, Blocks.farmland.getDefaultState());
                    case COARSE_DIRT:
                        return this.useHoe(
                            par0,
                            par1,
                            par2,
                            par3,
                            Blocks.dirt.getDefaultState().withProperty(BlockDirt.VARIANT, BlockDirt.DirtType.DIRT)
                        );
                }
            }
        }

        return false;
    }

    protected boolean useHoe(ItemStack par0, EntityPlayer par1, World par2, BlockPos par3, IBlockState par4) {
        par2.playSoundEffect(
            par3.getX() + 0.5F,
            par3.getY() + 0.5F,
            par3.getZ() + 0.5F,
            par4.getBlock().stepSound.getStepSound(),
            (par4.getBlock().stepSound.getVolume() + 1.0F) / 2.0F,
            par4.getBlock().stepSound.getFrequency() * 0.8F
        );
        if (par2.isRemote) {
            return true;
        }

        par2.setBlockState(par3, par4);
        par0.damageItem(1, par1);
        return true;
    }

    @Override
    public boolean isFull3D() {
        return true;
    }

    public String getMaterialName() {
        return this.theToolMaterial.toString();
    }
}
