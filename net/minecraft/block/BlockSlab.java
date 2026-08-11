package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockSlab extends Block {
    public static final PropertyEnum<BlockSlab.EnumBlockHalf> HALF = PropertyEnum.create(
        "half", BlockSlab.EnumBlockHalf.class
    );

    public BlockSlab(Material par0) {
        super(par0);
        if (this.isDouble()) {
            this.fullBlock = true;
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
        }

        this.setLightOpacity(255);
    }

    @Override
    protected boolean canSilkHarvest() {
        return false;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        if (this.isDouble()) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        } else {
            IBlockState var3 = par0.getBlockState(par1);
            if (var3.getBlock() == this) {
                if (var3.getValue(HALF) == BlockSlab.EnumBlockHalf.TOP) {
                    this.setBlockBounds(0.0F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F);
                } else {
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
                }
            }
        }
    }

    @Override
    public void setBlockBoundsForItemRender() {
        if (this.isDouble()) {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 1.0F);
        }
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.setBlockBoundsBasedOnState(par0, par1);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
    }

    @Override
    public boolean isOpaqueCube() {
        return this.isDouble();
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        IBlockState var9 = super.onBlockPlaced(par0, par1, par2, par3, par4, par5, par6, par7)
            .withProperty(HALF, BlockSlab.EnumBlockHalf.BOTTOM);
        return this.isDouble()
            ? var9
            : (
                par2 == EnumFacing.DOWN || par2 != EnumFacing.UP && !(par4 <= 0.5)
                    ? var9.withProperty(HALF, BlockSlab.EnumBlockHalf.TOP)
                    : var9
            );
    }

    @Override
    public int quantityDropped(Random par0) {
        return this.isDouble() ? 2 : 1;
    }

    @Override
    public boolean isFullCube() {
        return this.isDouble();
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        if (this.isDouble()) {
            return super.shouldSideBeRendered(par0, par1, par2);
        }

        if (par2 != EnumFacing.UP && par2 != EnumFacing.DOWN && !super.shouldSideBeRendered(par0, par1, par2)) {
            return false;
        }

        BlockPos var4 = par1.offset(par2.getOpposite());
        IBlockState var5 = par0.getBlockState(par1);
        IBlockState var6 = par0.getBlockState(var4);
        boolean var7 = isSlab(var5.getBlock()) && var5.getValue(HALF) == BlockSlab.EnumBlockHalf.TOP;
        boolean var8 = isSlab(var6.getBlock()) && var6.getValue(HALF) == BlockSlab.EnumBlockHalf.TOP;
        return var8
            ? (
                par2 == EnumFacing.DOWN
                    ? true
                    : (
                        par2 == EnumFacing.UP && super.shouldSideBeRendered(par0, par1, par2)
                            ? true
                            : !isSlab(var5.getBlock()) || !var7
                    )
            )
            : (
                par2 == EnumFacing.UP
                    ? true
                    : (
                        par2 == EnumFacing.DOWN && super.shouldSideBeRendered(par0, par1, par2)
                            ? true
                            : !isSlab(var5.getBlock()) || var7
                    )
            );
    }

    protected static boolean isSlab(Block par0) {
        return par0 == Blocks.stone_slab || par0 == Blocks.wooden_slab || par0 == Blocks.stone_slab2;
    }

    public abstract String getUnlocalizedName(int par0);

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        return super.getDamageValue(par0, par1) & 7;
    }

    public abstract boolean isDouble();

    public abstract IProperty<?> getVariantProperty();

    public abstract Object getVariant(ItemStack par0);

    public enum EnumBlockHalf implements IStringSerializable {
        TOP("top"),
        BOTTOM("bottom");

        private final String name;

        EnumBlockHalf(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.name;
        }

        @Override
        public String getName() {
            return this.name;
        }
    }
}
