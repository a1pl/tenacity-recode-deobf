package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.StatCollector;

public class BlockStone extends Block {
    public static final PropertyEnum<BlockStone.EnumType> VARIANT = PropertyEnum.create(
        "variant", BlockStone.EnumType.class
    );

    public BlockStone() {
        super(Material.rock);
        this.setDefaultState(this.blockState.getBaseState().withProperty(VARIANT, BlockStone.EnumType.STONE));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal(
            this.getUnlocalizedName() + "." + BlockStone.EnumType.STONE.getUnlocalizedName() + ".name"
        );
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(VARIANT).func_181072_c();
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return par0.getValue(VARIANT) == BlockStone.EnumType.STONE
            ? Item.getItemFromBlock(Blocks.cobblestone)
            : Item.getItemFromBlock(Blocks.stone);
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(VARIANT).getMetadata();
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (BlockStone.EnumType var7 : BlockStone.EnumType.values()) {
            par2.add(new ItemStack(par0, 1, var7.getMetadata()));
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(VARIANT, BlockStone.EnumType.byMetadata(par0));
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
        STONE(0, MapColor.stoneColor, "stone"),
        GRANITE(1, MapColor.dirtColor, "granite"),
        GRANITE_SMOOTH(2, MapColor.dirtColor, "smooth_granite", "graniteSmooth"),
        DIORITE(3, MapColor.quartzColor, "diorite"),
        DIORITE_SMOOTH(4, MapColor.quartzColor, "smooth_diorite", "dioriteSmooth"),
        ANDESITE(5, MapColor.stoneColor, "andesite"),
        ANDESITE_SMOOTH(6, MapColor.stoneColor, "smooth_andesite", "andesiteSmooth");

        private static final BlockStone.EnumType[] META_LOOKUP = new BlockStone.EnumType[values().length];
        private final int meta;
        private final String name;
        private final String unlocalizedName;
        private final MapColor field_181073_l;

        EnumType(int par2, MapColor par3, String par4) {
            this(par2, par3, par4, par4);
        }

        EnumType(int par2, MapColor par3, String par4, String par5) {
            this.meta = par2;
            this.name = par4;
            this.unlocalizedName = par5;
            this.field_181073_l = par3;
        }

        public int getMetadata() {
            return this.meta;
        }

        public MapColor func_181072_c() {
            return this.field_181073_l;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockStone.EnumType byMetadata(int par0) {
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
            for (BlockStone.EnumType var3 : values()) {
                META_LOOKUP[var3.getMetadata()] = var3;
            }
        }
    }
}
