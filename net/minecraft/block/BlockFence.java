package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemLead;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFence extends Block {
    public static final PropertyBool NORTH = PropertyBool.create("north");
    public static final PropertyBool EAST = PropertyBool.create("east");
    public static final PropertyBool SOUTH = PropertyBool.create("south");
    public static final PropertyBool WEST = PropertyBool.create("west");

    public BlockFence(Material par0) {
        this(par0, par0.getMaterialMapColor());
    }

    public BlockFence(Material par0, MapColor par1) {
        super(par0, par1);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(NORTH, false)
                .withProperty(EAST, false)
                .withProperty(SOUTH, false)
                .withProperty(WEST, false)
        );
        this.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        boolean var7 = this.canConnectTo(par0, par1.north());
        boolean var8 = this.canConnectTo(par0, par1.south());
        boolean var9 = this.canConnectTo(par0, par1.west());
        boolean var10 = this.canConnectTo(par0, par1.east());
        float var11 = 0.375F;
        float var12 = 0.625F;
        float var13 = 0.375F;
        float var14 = 0.625F;
        if (var7) {
            var13 = 0.0F;
        }

        if (var8) {
            var14 = 1.0F;
        }

        if (var7 || var8) {
            this.setBlockBounds(var11, 0.0F, var13, var12, 1.5F, var14);
            super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        }

        var13 = 0.375F;
        var14 = 0.625F;
        if (var9) {
            var11 = 0.0F;
        }

        if (var10) {
            var12 = 1.0F;
        }

        if (var9 || var10 || !var7 && !var8) {
            this.setBlockBounds(var11, 0.0F, var13, var12, 1.5F, var14);
            super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        }

        if (var7) {
            var13 = 0.0F;
        }

        if (var8) {
            var14 = 1.0F;
        }

        this.setBlockBounds(var11, 0.0F, var13, var12, 1.0F, var14);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        boolean var3 = this.canConnectTo(par0, par1.north());
        boolean var4 = this.canConnectTo(par0, par1.south());
        boolean var5 = this.canConnectTo(par0, par1.west());
        boolean var6 = this.canConnectTo(par0, par1.east());
        float var7 = 0.375F;
        float var8 = 0.625F;
        float var9 = 0.375F;
        float var10 = 0.625F;
        if (var3) {
            var9 = 0.0F;
        }

        if (var4) {
            var10 = 1.0F;
        }

        if (var5) {
            var7 = 0.0F;
        }

        if (var6) {
            var8 = 1.0F;
        }

        this.setBlockBounds(var7, 0.0F, var9, var8, 1.0F, var10);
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
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return false;
    }

    public boolean canConnectTo(IBlockAccess par0, BlockPos par1) {
        Block var3 = par0.getBlockState(par1).getBlock();
        return var3 == Blocks.barrier
            ? false
            : (
                (!(var3 instanceof BlockFence) || var3.blockMaterial != this.blockMaterial)
                        && !(var3 instanceof BlockFenceGate)
                    ? (
                        var3.blockMaterial.isOpaque() && var3.isFullCube()
                            ? var3.blockMaterial != Material.gourd
                            : false
                    )
                    : true
            );
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return true;
    }

    @Override
    public boolean onBlockActivated(
        World par0,
        BlockPos par1,
        IBlockState par2,
        EntityPlayer par3,
        EnumFacing par4,
        float par5,
        float par6,
        float par7
    ) {
        return par0.isRemote ? true : ItemLead.attachToFence(par3, par0, par1);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return 0;
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0.withProperty(NORTH, this.canConnectTo(par1, par2.north()))
            .withProperty(EAST, this.canConnectTo(par1, par2.east()))
            .withProperty(SOUTH, this.canConnectTo(par1, par2.south()))
            .withProperty(WEST, this.canConnectTo(par1, par2.west()));
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, NORTH, EAST, WEST, SOUTH);
    }
}
