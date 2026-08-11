package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.World;

public class BlockQuartz extends Block {
    public static final PropertyEnum<BlockQuartz.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockQuartz.EnumType.class
    );

    public BlockQuartz() {
        super(Material.rock);
        this.setDefaultState(this.blockState.getBaseState().withProperty(VARIANT, BlockQuartz.EnumType.DEFAULT));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        if (par6 == BlockQuartz.EnumType.LINES_Y.getMetadata()) {
            switch (par2.getAxis()) {
                case Z:
                    return this.getDefaultState().withProperty(VARIANT, BlockQuartz.EnumType.LINES_Z);
                case X:
                    return this.getDefaultState().withProperty(VARIANT, BlockQuartz.EnumType.LINES_X);
                case Y:
                default:
                    return this.getDefaultState().withProperty(VARIANT, BlockQuartz.EnumType.LINES_Y);
            }
        } else {
            return par6 == BlockQuartz.EnumType.CHISELED.getMetadata()
                ? this.getDefaultState().withProperty(VARIANT, BlockQuartz.EnumType.CHISELED)
                : this.getDefaultState().withProperty(VARIANT, BlockQuartz.EnumType.DEFAULT);
        }
    }

    @Override
    public int damageDropped(IBlockState par0) {
        BlockQuartz.EnumType var2 = par0.getValue(VARIANT);
        return var2 != BlockQuartz.EnumType.LINES_X && var2 != BlockQuartz.EnumType.LINES_Z
            ? var2.getMetadata()
            : BlockQuartz.EnumType.LINES_Y.getMetadata();
    }

    @Override
    protected ItemStack createStackedBlock(IBlockState par0) {
        BlockQuartz.EnumType var2 = par0.getValue(VARIANT);
        return var2 != BlockQuartz.EnumType.LINES_X && var2 != BlockQuartz.EnumType.LINES_Z
            ? super.createStackedBlock(par0)
            : new ItemStack(Item.getItemFromBlock(this), 1, BlockQuartz.EnumType.LINES_Y.getMetadata());
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(par0, 1, BlockQuartz.EnumType.DEFAULT.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockQuartz.EnumType.CHISELED.getMetadata()));
        par2.add(new ItemStack(par0, 1, BlockQuartz.EnumType.LINES_Y.getMetadata()));
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return MapColor.quartzColor;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(VARIANT, BlockQuartz.EnumType.byMetadata(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, VARIANT);
    }

    public enum EnumType implements IStringSerializable {
        DEFAULT(0, "default", "default"),
        CHISELED(1, "chiseled", "chiseled"),
        LINES_Y(2, "lines_y", "lines"),
        LINES_X(3, "lines_x", "lines"),
        LINES_Z(4, "lines_z", "lines");

        private static final BlockQuartz.EnumType[] META_LOOKUP = new BlockQuartz.EnumType[values().length];
        private final int meta;
        private final String field_176805_h;
        private final String unlocalizedName;

        EnumType(int par2, String par3, String par4) {
            this.meta = par2;
            this.field_176805_h = par3;
            this.unlocalizedName = par4;
        }

        public int getMetadata() {
            return this.meta;
        }

        @Override
        public String toString() {
            return this.unlocalizedName;
        }

        public static BlockQuartz.EnumType byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            return META_LOOKUP[par0];
        }

        @Override
        public String getName() {
            return this.field_176805_h;
        }

        static {
            for (BlockQuartz.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
