package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockColored extends Block {
    public static final PropertyEnum<EnumDyeColor> COLOR = PropertyEnum.create("color", EnumDyeColor.class);

    public BlockColored(Material par0) {
        super(par0);
        this.setDefaultState(this.blockState.getBaseState().withProperty(COLOR, EnumDyeColor.WHITE));
        this.setCreativeTab(CreativeTabs.tabBlock);
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(COLOR).getMetadata();
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (EnumDyeColor var7 : EnumDyeColor.values()) {
            par2.add(new ItemStack(par0, 1, var7.getMetadata()));
        }
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(COLOR).getMapColor();
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(COLOR, EnumDyeColor.byMetadata(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(COLOR).getMetadata();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, COLOR);
    }
}
