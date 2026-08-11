package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockPistonExtension extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing");
    public static final PropertyEnum<BlockPistonExtension.EnumPistonType> TYPE = PropertyEnum.create(
        "type", BlockPistonExtension.EnumPistonType.class
    );
    public static final PropertyBool SHORT = PropertyBool.create("short");

    public BlockPistonExtension() {
        super(Material.piston);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(TYPE, BlockPistonExtension.EnumPistonType.DEFAULT)
                .withProperty(SHORT, false)
        );
        this.setStepSound(soundTypePiston);
        this.setHardness(0.5F);
    }

    @Override
    public void onBlockHarvested(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        if (par3.capabilities.isCreativeMode) {
            EnumFacing var5 = par2.getValue(FACING);
            if (var5 != null) {
                BlockPos var6 = par1.offset(var5.getOpposite());
                Block var7 = par0.getBlockState(var6).getBlock();
                if (var7 == Blocks.piston || var7 == Blocks.sticky_piston) {
                    par0.setBlockToAir(var6);
                }
            }
        }

        super.onBlockHarvested(par0, par1, par2, par3);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        super.breakBlock(par0, par1, par2);
        EnumFacing var4 = par2.getValue(FACING).getOpposite();
        par1 = par1.offset(var4);
        IBlockState var5 = par0.getBlockState(par1);
        if ((var5.getBlock() == Blocks.piston || var5.getBlock() == Blocks.sticky_piston)
            && var5.getValue(BlockPistonBase.EXTENDED)) {
            var5.getBlock().dropBlockAsItem(par0, par1, var5, 0);
            par0.setBlockToAir(par1);
        }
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
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return false;
    }

    @Override
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        return false;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.applyHeadBounds(par2);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.applyCoreBounds(par2);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    private void applyCoreBounds(IBlockState par0) {
        float var2 = 0.25F;
        float var3 = 0.375F;
        float var4 = 0.625F;
        float var5 = 0.25F;
        float var6 = 0.75F;
        switch ((EnumFacing)par0.getValue(FACING)) {
            case DOWN:
                this.setBlockBounds(0.375F, 0.25F, 0.375F, 0.625F, 1.0F, 0.625F);
                break;
            case UP:
                this.setBlockBounds(0.375F, 0.0F, 0.375F, 0.625F, 0.75F, 0.625F);
                break;
            case NORTH:
                this.setBlockBounds(0.25F, 0.375F, 0.25F, 0.75F, 0.625F, 1.0F);
                break;
            case SOUTH:
                this.setBlockBounds(0.25F, 0.375F, 0.0F, 0.75F, 0.625F, 0.75F);
                break;
            case WEST:
                this.setBlockBounds(0.375F, 0.25F, 0.25F, 0.625F, 0.75F, 1.0F);
                break;
            case EAST:
                this.setBlockBounds(0.0F, 0.375F, 0.25F, 0.75F, 0.625F, 0.75F);
        }
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.applyHeadBounds(par0.getBlockState(par1));
    }

    public void applyHeadBounds(IBlockState par0) {
        float var2 = 0.25F;
        EnumFacing var3 = par0.getValue(FACING);
        if (var3 != null) {
            switch (var3) {
                case DOWN:
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.25F, 1.0F);
                    break;
                case UP:
                    this.setBlockBounds(0.0F, 0.75F, 0.0F, 1.0F, 1.0F, 1.0F);
                    break;
                case NORTH:
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.25F);
                    break;
                case SOUTH:
                    this.setBlockBounds(0.0F, 0.0F, 0.75F, 1.0F, 1.0F, 1.0F);
                    break;
                case WEST:
                    this.setBlockBounds(0.0F, 0.0F, 0.0F, 0.25F, 1.0F, 1.0F);
                    break;
                case EAST:
                    this.setBlockBounds(0.75F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            }
        }
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        EnumFacing var5 = par2.getValue(FACING);
        BlockPos var6 = par1.offset(var5.getOpposite());
        IBlockState var7 = par0.getBlockState(var6);
        if (var7.getBlock() != Blocks.piston && var7.getBlock() != Blocks.sticky_piston) {
            par0.setBlockToAir(par1);
        } else {
            var7.getBlock().onNeighborBlockChange(par0, var6, var7, par3);
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return true;
    }

    public static EnumFacing getFacing(int par0) {
        int var1 = par0 & 7;
        return var1 > 5 ? null : EnumFacing.getFront(var1);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return par0.getBlockState(par1).getValue(TYPE) == BlockPistonExtension.EnumPistonType.STICKY
            ? Item.getItemFromBlock(Blocks.sticky_piston)
            : Item.getItemFromBlock(Blocks.piston);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, getFacing(par0))
            .withProperty(
                TYPE,
                (par0 & 8) > 0
                    ? BlockPistonExtension.EnumPistonType.STICKY
                    : BlockPistonExtension.EnumPistonType.DEFAULT
            );
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getIndex();
        if (par0.getValue(TYPE) == BlockPistonExtension.EnumPistonType.STICKY) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, TYPE, SHORT);
    }

    public enum EnumPistonType implements IStringSerializable {
        DEFAULT("normal"),
        STICKY("sticky");

        private final String VARIANT;

        EnumPistonType(String par2) {
            this.VARIANT = par2;
        }

        @Override
        public String toString() {
            return this.VARIANT;
        }

        @Override
        public String getName() {
            return this.VARIANT;
        }
    }
}
