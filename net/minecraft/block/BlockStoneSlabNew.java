package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public abstract class BlockStoneSlabNew extends BlockSlab {
    public static final PropertyBool SEAMLESS = PropertyBool.create("seamless");
    public static final PropertyEnum<BlockStoneSlabNew.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockStoneSlabNew.EnumType.class
    );

    public BlockStoneSlabNew() {
        super(Material.rock);
        IBlockState var1 = this.blockState.getBaseState();
        if (this.isDouble()) {
            var1 = var1.withProperty(SEAMLESS, false);
        } else {
            var1 = var1.withProperty(HALF, BlockSlab.EnumBlockHalf.BOTTOM);
        }

        this.setDefaultState(var1.withProperty(VARIANT, BlockStoneSlabNew.EnumType.RED_SANDSTONE));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal(this.getUnlocalizedName() + ".red_sandstone.name");
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.stone_slab2);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.stone_slab2);
    }

    @Override
    public String getUnlocalizedName(int par0) {
        return super.getUnlocalizedName() + "." + BlockStoneSlabNew.EnumType.byMetadata(par0).getUnlocalizedName();
    }

    @Override
    public IProperty<?> getVariantProperty() {
        return VARIANT;
    }

    @Override
    public Object getVariant(ItemStack par0) {
        return BlockStoneSlabNew.EnumType.byMetadata(par0.getMetadata() & 7);
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        if (par0 != Item.getItemFromBlock(Blocks.double_stone_slab2)) {
            for (BlockStoneSlabNew.EnumType var7 : BlockStoneSlabNew.EnumType.values()) {
                par2.add(new ItemStack(par0, 1, var7.getMetadata()));
            }
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        IBlockState var2 = this.getDefaultState()
            .withProperty(VARIANT, BlockStoneSlabNew.EnumType.byMetadata(par0 & 7));
        if (this.isDouble()) {
            var2 = var2.withProperty(SEAMLESS, (par0 & 8) != 0);
        } else {
            var2 = var2.withProperty(
                HALF, (par0 & 8) == 0 ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP
            );
        }

        return var2;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(VARIANT).getMetadata();
        if (this.isDouble()) {
            if (par0.getValue(SEAMLESS)) {
                var2 |= 8;
            }
        } else if (par0.getValue(HALF) == BlockSlab.EnumBlockHalf.TOP) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return this.isDouble() ? new BlockState(this, SEAMLESS, VARIANT) : new BlockState(this, HALF, VARIANT);
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(VARIANT).func_181068_c();
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    public enum EnumType implements IStringSerializable {
        RED_SANDSTONE(0, "red_sandstone", BlockSand.EnumType.RED_SAND.getMapColor());

        private static final BlockStoneSlabNew.EnumType[] META_LOOKUP = new BlockStoneSlabNew.EnumType[values().length];
        private final int meta;
        private final String name;
        private final MapColor field_181069_e;

        EnumType(int par2, String par3, MapColor par4) {
            this.meta = par2;
            this.name = par3;
            this.field_181069_e = par4;
        }

        public int getMetadata() {
            return this.meta;
        }

        public MapColor func_181068_c() {
            return this.field_181069_e;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockStoneSlabNew.EnumType byMetadata(int par0) {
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
            return this.name;
        }

        static {
            for (BlockStoneSlabNew.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
