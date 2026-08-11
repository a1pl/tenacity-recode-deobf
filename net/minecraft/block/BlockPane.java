package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPane extends Block {
    public static final PropertyBool NORTH = PropertyBool.create("north");
    public static final PropertyBool EAST = PropertyBool.create("east");
    public static final PropertyBool SOUTH = PropertyBool.create("south");
    public static final PropertyBool WEST = PropertyBool.create("west");
    private final boolean canDrop;

    protected BlockPane(Material par0, boolean par1) {
        super(par0);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(NORTH, false)
                .withProperty(EAST, false)
                .withProperty(SOUTH, false)
                .withProperty(WEST, false)
        );
        this.canDrop = par1;
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0.withProperty(NORTH, this.canPaneConnectToBlock(par1.getBlockState(par2.north()).getBlock()))
            .withProperty(SOUTH, this.canPaneConnectToBlock(par1.getBlockState(par2.south()).getBlock()))
            .withProperty(WEST, this.canPaneConnectToBlock(par1.getBlockState(par2.west()).getBlock()))
            .withProperty(EAST, this.canPaneConnectToBlock(par1.getBlockState(par2.east()).getBlock()));
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return !this.canDrop ? null : super.getItemDropped(par0, par1, par2);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return par0.getBlockState(par1).getBlock() == this ? false : super.shouldSideBeRendered(par0, par1, par2);
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        boolean var7 = this.canPaneConnectToBlock(par0.getBlockState(par1.north()).getBlock());
        boolean var8 = this.canPaneConnectToBlock(par0.getBlockState(par1.south()).getBlock());
        boolean var9 = this.canPaneConnectToBlock(par0.getBlockState(par1.west()).getBlock());
        boolean var10 = this.canPaneConnectToBlock(par0.getBlockState(par1.east()).getBlock());
        if ((!var9 || !var10) && (var9 || var10 || var7 || var8)) {
            if (var9) {
                this.setBlockBounds(0.0F, 0.0F, 0.4375F, 0.5F, 1.0F, 0.5625F);
                super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
            } else if (var10) {
                this.setBlockBounds(0.5F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
                super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
            }
        } else {
            this.setBlockBounds(0.0F, 0.0F, 0.4375F, 1.0F, 1.0F, 0.5625F);
            super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        }

        if ((!var7 || !var8) && (var9 || var10 || var7 || var8)) {
            if (var7) {
                this.setBlockBounds(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 0.5F);
                super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
            } else if (var8) {
                this.setBlockBounds(0.4375F, 0.0F, 0.5F, 0.5625F, 1.0F, 1.0F);
                super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
            }
        } else {
            this.setBlockBounds(0.4375F, 0.0F, 0.0F, 0.5625F, 1.0F, 1.0F);
            super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        }
    }

    @Override
    public void setBlockBoundsForItemRender() {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        float var3 = 0.4375F;
        float var4 = 0.5625F;
        float var5 = 0.4375F;
        float var6 = 0.5625F;
        boolean var7 = this.canPaneConnectToBlock(par0.getBlockState(par1.north()).getBlock());
        boolean var8 = this.canPaneConnectToBlock(par0.getBlockState(par1.south()).getBlock());
        boolean var9 = this.canPaneConnectToBlock(par0.getBlockState(par1.west()).getBlock());
        boolean var10 = this.canPaneConnectToBlock(par0.getBlockState(par1.east()).getBlock());
        if ((!var9 || !var10) && (var9 || var10 || var7 || var8)) {
            if (var9) {
                var3 = 0.0F;
            } else if (var10) {
                var4 = 1.0F;
            }
        } else {
            var3 = 0.0F;
            var4 = 1.0F;
        }

        if ((!var7 || !var8) && (var9 || var10 || var7 || var8)) {
            if (var7) {
                var5 = 0.0F;
            } else if (var8) {
                var6 = 1.0F;
            }
        } else {
            var5 = 0.0F;
            var6 = 1.0F;
        }

        this.setBlockBounds(var3, 0.0F, var5, var4, 1.0F, var6);
    }

    public final boolean canPaneConnectToBlock(Block par0) {
        return par0.isFullBlock()
            || par0 == this
            || par0 == Blocks.glass
            || par0 == Blocks.stained_glass
            || par0 == Blocks.stained_glass_pane
            || par0 instanceof BlockPane;
    }

    @Override
    protected boolean canSilkHarvest() {
        return true;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT_MIPPED;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, NORTH, EAST, WEST, SOUTH);
    }
}
