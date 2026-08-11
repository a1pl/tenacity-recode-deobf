package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class ItemSlab extends ItemBlock {
    private final BlockSlab singleSlab;
    private final BlockSlab doubleSlab;

    public ItemSlab(Block par0, BlockSlab par1, BlockSlab par2) {
        super(par0);
        this.singleSlab = par1;
        this.doubleSlab = par2;
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
    }

    @Override
    public int getMetadata(int par0) {
        return par0;
    }

    @Override
    public String getUnlocalizedName(ItemStack par0) {
        return this.singleSlab.getUnlocalizedName(par0.getMetadata());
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

        if (!par1.canPlayerEdit(par3.offset(par4), par4, par0)) {
            return false;
        }

        Object var9 = this.singleSlab.getVariant(par0);
        IBlockState var10 = par2.getBlockState(par3);
        if (var10.getBlock() == this.singleSlab) {
            IProperty var11 = this.singleSlab.getVariantProperty();
            Comparable var12 = var10.getValue(var11);
            BlockSlab.EnumBlockHalf var13 = var10.getValue(BlockSlab.HALF);
            if ((
                    par4 == EnumFacing.UP && var13 == BlockSlab.EnumBlockHalf.BOTTOM
                        || par4 == EnumFacing.DOWN && var13 == BlockSlab.EnumBlockHalf.TOP
                )
                && var12 == var9) {
                IBlockState var14 = this.doubleSlab.getDefaultState().withProperty(var11, var12);
                if (par2.checkNoEntityCollision(this.doubleSlab.getCollisionBoundingBox(par2, par3, var14))
                    && par2.setBlockState(par3, var14, 3)) {
                    par2.playSoundEffect(
                        par3.getX() + 0.5F,
                        par3.getY() + 0.5F,
                        par3.getZ() + 0.5F,
                        this.doubleSlab.stepSound.getPlaceSound(),
                        (this.doubleSlab.stepSound.getVolume() + 1.0F) / 2.0F,
                        this.doubleSlab.stepSound.getFrequency() * 0.8F
                    );
                    par0.stackSize--;
                }

                return true;
            }
        }

        return this.tryPlace(par0, par2, par3.offset(par4), var9)
            ? true
            : super.onItemUse(par0, par1, par2, par3, par4, par5, par6, par7);
    }

    @Override
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2, EntityPlayer par3, ItemStack par4) {
        BlockPos var6 = par1;
        IProperty var7 = this.singleSlab.getVariantProperty();
        Object var8 = this.singleSlab.getVariant(par4);
        IBlockState var9 = par0.getBlockState(par1);
        if (var9.getBlock() == this.singleSlab) {
            boolean var10 = var9.getValue(BlockSlab.HALF) == BlockSlab.EnumBlockHalf.TOP;
            if ((par2 == EnumFacing.UP && !var10 || par2 == EnumFacing.DOWN && var10) && var8 == var9.getValue(var7)) {
                return true;
            }
        }

        par1 = par1.offset(par2);
        IBlockState var12 = par0.getBlockState(par1);
        return var12.getBlock() == this.singleSlab && var8 == var12.getValue(var7)
            ? true
            : super.canPlaceBlockOnSide(par0, var6, par2, par3, par4);
    }

    private boolean tryPlace(ItemStack par0, World par1, BlockPos par2, Object par3) {
        IBlockState var5 = par1.getBlockState(par2);
        if (var5.getBlock() == this.singleSlab) {
            Comparable var6 = var5.getValue((IProperty<Comparable>)this.singleSlab.getVariantProperty());
            if (var6 == par3) {
                IBlockState var7 = this.doubleSlab
                    .getDefaultState()
                    .withProperty(this.singleSlab.getVariantProperty(), var6);
                if (par1.checkNoEntityCollision(this.doubleSlab.getCollisionBoundingBox(par1, par2, var7))
                    && par1.setBlockState(par2, var7, 3)) {
                    par1.playSoundEffect(
                        par2.getX() + 0.5F,
                        par2.getY() + 0.5F,
                        par2.getZ() + 0.5F,
                        this.doubleSlab.stepSound.getPlaceSound(),
                        (this.doubleSlab.stepSound.getVolume() + 1.0F) / 2.0F,
                        this.doubleSlab.stepSound.getFrequency() * 0.8F
                    );
                    par0.stackSize--;
                }

                return true;
            }
        }

        return false;
    }
}
