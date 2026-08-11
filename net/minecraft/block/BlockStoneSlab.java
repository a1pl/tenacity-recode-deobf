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
import net.minecraft.world.World;

public abstract class BlockStoneSlab extends BlockSlab {
    public static final PropertyBool SEAMLESS = PropertyBool.create("seamless");
    public static final PropertyEnum<BlockStoneSlab.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockStoneSlab.EnumType.class
    );

    public BlockStoneSlab() {
        super(Material.rock);
        IBlockState var1 = this.blockState.getBaseState();
        if (this.isDouble()) {
            var1 = var1.withProperty(SEAMLESS, false);
        } else {
            var1 = var1.withProperty(HALF, BlockSlab.EnumBlockHalf.BOTTOM);
        }

        this.setDefaultState(var1.withProperty(VARIANT, BlockStoneSlab.EnumType.STONE));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.stone_slab);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.stone_slab);
    }

    @Override
    public String getUnlocalizedName(int par0) {
        return super.getUnlocalizedName() + "." + BlockStoneSlab.EnumType.byMetadata(par0).getUnlocalizedName();
    }

    @Override
    public IProperty<?> getVariantProperty() {
        return VARIANT;
    }

    @Override
    public Object getVariant(ItemStack par0) {
        return BlockStoneSlab.EnumType.byMetadata(par0.getMetadata() & 7);
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        if (par0 != Item.getItemFromBlock(Blocks.double_stone_slab)) {
            for (BlockStoneSlab.EnumType var7 : BlockStoneSlab.EnumType.values()) {
                if (var7 != BlockStoneSlab.EnumType.WOOD) {
                    par2.add(new ItemStack(par0, 1, var7.getMetadata()));
                }
            }
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        IBlockState var2 = this.getDefaultState().withProperty(VARIANT, BlockStoneSlab.EnumType.byMetadata(par0 & 7));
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
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(VARIANT).func_181074_c();
    }

    public enum EnumType implements IStringSerializable {
        STONE(0, MapColor.stoneColor, "stone"),
        SAND(1, MapColor.sandColor, "sandstone", "sand"),
        WOOD(2, MapColor.woodColor, "wood_old", "wood"),
        COBBLESTONE(3, MapColor.stoneColor, "cobblestone", "cobble"),
        BRICK(4, MapColor.redColor, "brick"),
        SMOOTHBRICK(5, MapColor.stoneColor, "stone_brick", "smoothStoneBrick"),
        NETHERBRICK(6, MapColor.netherrackColor, "nether_brick", "netherBrick"),
        QUARTZ(7, MapColor.quartzColor, "quartz");

        private static final BlockStoneSlab.EnumType[] META_LOOKUP = new BlockStoneSlab.EnumType[values().length];
        private final int meta;
        private final MapColor field_181075_k;
        private final String name;
        private final String unlocalizedName;

        EnumType(int par2, MapColor par3, String par4) {
            this(par2, par3, par4, par4);
        }

        EnumType(int par2, MapColor par3, String par4, String par5) {
            this.meta = par2;
            this.field_181075_k = par3;
            this.name = par4;
            this.unlocalizedName = par5;
        }

        public int getMetadata() {
            return this.meta;
        }

        public MapColor func_181074_c() {
            return this.field_181075_k;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockStoneSlab.EnumType byMetadata(int par0) {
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
            for (BlockStoneSlab.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
