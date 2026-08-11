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
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockStainedGlassPane extends BlockPane {
    public static final PropertyEnum<EnumDyeColor> COLOR = PropertyEnum.create("color", EnumDyeColor.class);

    public BlockStainedGlassPane() {
        super(Material.glass, false);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(NORTH, false)
                .withProperty(EAST, false)
                .withProperty(SOUTH, false)
                .withProperty(WEST, false)
                .withProperty(COLOR, EnumDyeColor.WHITE)
        );
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public int damageDropped(IBlockState par0) {
        return par0.getValue(COLOR).getMetadata();
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        for (int var4 = 0; var4 < EnumDyeColor.values().length; var4++) {
            par2.add(new ItemStack(par0, 1, var4));
        }
    }

    @Override
    public MapColor getMapColor(IBlockState par0) {
        return par0.getValue(COLOR).getMapColor();
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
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
        return new BlockState(this, NORTH, EAST, WEST, SOUTH, COLOR);
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            BlockBeacon.updateColorAsync(par0, par1);
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        if (!par0.isRemote) {
            BlockBeacon.updateColorAsync(par0, par1);
        }
    }
}
