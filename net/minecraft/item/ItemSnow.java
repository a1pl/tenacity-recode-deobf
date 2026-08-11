package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSnow;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemSnow extends ItemBlock {
    public ItemSnow(Block par0) {
        super(par0);
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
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
        if (par0.stackSize == 0) {
            return false;
        }

        if (!par1.canPlayerEdit(par3, par4, par0)) {
            return false;
        }

        IBlockState var9 = par2.getBlockState(par3);
        Block var10 = var9.getBlock();
        BlockPos var11 = par3;
        if ((par4 != EnumFacing.UP || var10 != this.block) && !var10.isReplaceable(par2, par3)) {
            var11 = par3.offset(par4);
            var9 = par2.getBlockState(var11);
            var10 = var9.getBlock();
        }

        if (var10 == this.block) {
            int var12 = var9.getValue(BlockSnow.LAYERS);
            if (var12 <= 7) {
                IBlockState var13 = var9.withProperty(BlockSnow.LAYERS, var12 + 1);
                AxisAlignedBB var14 = this.block.getCollisionBoundingBox(par2, var11, var13);
                if (var14 != null && par2.checkNoEntityCollision(var14) && par2.setBlockState(var11, var13, 2)) {
                    par2.playSoundEffect(
                        var11.getX() + 0.5F,
                        var11.getY() + 0.5F,
                        var11.getZ() + 0.5F,
                        this.block.stepSound.getPlaceSound(),
                        (this.block.stepSound.getVolume() + 1.0F) / 2.0F,
                        this.block.stepSound.getFrequency() * 0.8F
                    );
                    par0.stackSize--;
                    return true;
                }
            }
        }

        return super.onItemUse(par0, par1, par2, var11, par4, par5, par6, par7);
    }

    @Override
    public int getMetadata(int par0) {
        return par0;
    }
}
