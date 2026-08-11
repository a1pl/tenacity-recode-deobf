package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemReed extends Item {
    private Block block;

    public ItemReed(Block par0) {
        this.block = par0;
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
        IBlockState var9 = par2.getBlockState(par3);
        Block var10 = var9.getBlock();
        if (var10 == Blocks.snow_layer && var9.getValue(BlockSnow.LAYERS) < 1) {
            par4 = EnumFacing.UP;
        } else if (!var10.isReplaceable(par2, par3)) {
            par3 = par3.offset(par4);
        }

        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        if (par0.stackSize == 0) {
            return false;
        }

        if (par2.canBlockBePlaced(this.block, par3, false, par4, (Entity)null, par0)) {
            IBlockState var11 = this.block.onBlockPlaced(par2, par3, par4, par5, par6, par7, 0, par1);
            if (par2.setBlockState(par3, var11, 3)) {
                var11 = par2.getBlockState(par3);
                if (var11.getBlock() == this.block) {
                    ItemBlock.setTileEntityNBT(par2, par1, par3, par0);
                    var11.getBlock().onBlockPlacedBy(par2, par3, var11, par1, par0);
                }

                par2.playSoundEffect(
                    par3.getX() + 0.5F,
                    par3.getY() + 0.5F,
                    par3.getZ() + 0.5F,
                    this.block.stepSound.getPlaceSound(),
                    (this.block.stepSound.getVolume() + 1.0F) / 2.0F,
                    this.block.stepSound.getFrequency() * 0.8F
                );
                par0.stackSize--;
                return true;
            }
        }

        return false;
    }
}
