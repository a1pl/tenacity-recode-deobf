package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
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
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockDirt extends Block {
    public static final PropertyEnum<BlockDirt.DirtType> VARIANT = PropertyEnum.create(
        "variant", BlockDirt.DirtType.class
    );
    public static final PropertyBool SNOWY = PropertyBool.create("snowy");

    protected BlockDirt() {
        super(Material.ground);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(VARIANT, BlockDirt.DirtType.DIRT).withProperty(SNOWY, false)
        );
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(VARIANT).func_181066_d();
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        if (par0.getValue(VARIANT) == BlockDirt.DirtType.PODZOL) {
            Block var4 = par1.getBlockState(par2.up()).getBlock();
            par0 = par0.withProperty(SNOWY, var4 == Blocks.snow || var4 == Blocks.snow_layer);
        }

        return par0;
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        par2.add(new ItemStack(this, 1, BlockDirt.DirtType.DIRT.getMetadata()));
        par2.add(new ItemStack(this, 1, BlockDirt.DirtType.COARSE_DIRT.getMetadata()));
        par2.add(new ItemStack(this, 1, BlockDirt.DirtType.PODZOL.getMetadata()));
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        return var3.getBlock() != this ? 0 : var3.getValue(VARIANT).getMetadata();
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(VARIANT, BlockDirt.DirtType.byMetadata(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, VARIANT, SNOWY);
    }

    @Override
    public int damageDropped(IBlockState par0) {
        BlockDirt.DirtType var2 = par0.getValue(VARIANT);
        if (var2 == BlockDirt.DirtType.PODZOL) {
            var2 = BlockDirt.DirtType.DIRT;
        }

        return var2.getMetadata();
    }

    public enum DirtType implements IStringSerializable {
        DIRT(0, "dirt", "default", MapColor.dirtColor),
        COARSE_DIRT(1, "coarse_dirt", "coarse", MapColor.dirtColor),
        PODZOL(2, "podzol", MapColor.obsidianColor);

        private static final BlockDirt.DirtType[] METADATA_LOOKUP = new BlockDirt.DirtType[values().length];
        private final int metadata;
        private final String name;
        private final String unlocalizedName;
        private final MapColor field_181067_h;

        DirtType(int par2, String par3, MapColor par4) {
            this(par2, par3, par3, par4);
        }

        DirtType(int par2, String par3, String par4, MapColor par5) {
            this.metadata = par2;
            this.name = par3;
            this.unlocalizedName = par4;
            this.field_181067_h = par5;
        }

        public int getMetadata() {
            return this.metadata;
        }

        public String getUnlocalizedName() {
            return this.unlocalizedName;
        }

        public MapColor func_181066_d() {
            return this.field_181067_h;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockDirt.DirtType byMetadata(int par0) {
            if (par0 < 0 || par0 >= METADATA_LOOKUP.length) {
                par0 = 0;
            }

            return METADATA_LOOKUP[par0];
        }

        @Override
        public String getName() {
            return this.name;
        }

        static {
            for (BlockDirt.DirtType var3 : values()) {
                METADATA_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
