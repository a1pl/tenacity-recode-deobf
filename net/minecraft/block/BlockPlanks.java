package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IStringSerializable;

public class BlockPlanks extends Block {
    public static final PropertyEnum<BlockPlanks.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockPlanks.EnumType.class
    );

    public BlockPlanks() {
        super(Material.wood);
        this.setDefaultState(this.blockState.getBaseState().withProperty(VARIANT, BlockPlanks.EnumType.OAK));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (BlockPlanks.EnumType var7 : BlockPlanks.EnumType.values()) {
            par2.add(new ItemStack(par0, 1, var7.getMetadata()));
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(VARIANT, BlockPlanks.EnumType.byMetadata(par0));
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(VARIANT).getMapColor();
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
        OAK(0, "oak", MapColor.woodColor),
        SPRUCE(1, "spruce", MapColor.obsidianColor),
        BIRCH(2, "birch", MapColor.sandColor),
        JUNGLE(3, "jungle", MapColor.dirtColor),
        ACACIA(4, "acacia", MapColor.adobeColor),
        DARK_OAK(5, "dark_oak", "big_oak", MapColor.brownColor);

        private static final BlockPlanks.EnumType[] META_LOOKUP = new BlockPlanks.EnumType[values().length];
        private final int meta;
        private final String name;
        private final String unlocalizedName;
        private final MapColor mapColor;

        EnumType(int par2, String par3, MapColor par4) {
            this(par2, par3, par3, par4);
        }

        EnumType(int par2, String par3, String par4, MapColor par5) {
            this.meta = par2;
            this.name = par3;
            this.unlocalizedName = par4;
            this.mapColor = par5;
        }

        public int getMetadata() {
            return this.meta;
        }

        public MapColor getMapColor() {
            return this.mapColor;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockPlanks.EnumType byMetadata(int par0) {
            if (par0 < 0 || par0 >= META_LOOKUP.length) {
                par0 = 0;
            }

            return META_LOOKUP[par0];
        }

        @Override
        public String getName() {
            return this.name;
        }

        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }

        static {
            for (BlockPlanks.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
