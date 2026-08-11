package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.World;

public class BlockHugeMushroom extends Block {
    public static final PropertyEnum<BlockHugeMushroom.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockHugeMushroom.EnumType.class
    );
    private final Block smallBlock;

    public BlockHugeMushroom(Material par0, MapColor par1, Block par2) {
        super(par0, par1);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(VARIANT, BlockHugeMushroom.EnumType.ALL_OUTSIDE)
        );
        this.smallBlock = par2;
    }

    @Override
    public int quantityDropped(Random par0) {
        return Math.max(0, par0.nextInt(10) - 7);
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        switch ((BlockHugeMushroom.EnumType)par0.getValue(VARIANT)) {
            case ALL_STEM:
                return MapColor.clothColor;
            case ALL_INSIDE:
                return MapColor.sandColor;
            case STEM:
                return MapColor.sandColor;
            default:
                return super.getMapColor(par0);
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(this.smallBlock);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(this.smallBlock);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState();
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(VARIANT, BlockHugeMushroom.EnumType.byMetadata(par0));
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
        NORTH_WEST(1, "north_west"),
        NORTH(2, "north"),
        NORTH_EAST(3, "north_east"),
        WEST(4, "west"),
        CENTER(5, "center"),
        EAST(6, "east"),
        SOUTH_WEST(7, "south_west"),
        SOUTH(8, "south"),
        SOUTH_EAST(9, "south_east"),
        STEM(10, "stem"),
        ALL_INSIDE(0, "all_inside"),
        ALL_OUTSIDE(14, "all_outside"),
        ALL_STEM(15, "all_stem");

        private static final BlockHugeMushroom.EnumType[] META_LOOKUP = new BlockHugeMushroom.EnumType[16];
        private final int meta;
        private final String name;

        EnumType(int par2, String par3) {
            this.meta = par2;
            this.name = par3;
        }

        public int getMetadata() {
            return this.meta;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockHugeMushroom.EnumType byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            BlockHugeMushroom.EnumType var1 = META_LOOKUP[par0];
            return var1 == null ? META_LOOKUP[0] : var1;
        }

        @Override
        public String getName() {
            return this.name;
        }

        static {
            for (BlockHugeMushroom.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
