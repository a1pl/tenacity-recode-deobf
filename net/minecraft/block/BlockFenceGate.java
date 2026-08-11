package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFenceGate extends BlockDirectional {
    public static final PropertyBool OPEN = PropertyBool.create("open");
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    public static final PropertyBool IN_WALL = PropertyBool.create("in_wall");

    public BlockFenceGate(BlockPlanks.EnumType par0) {
        super(Material.wood, par0.getMapColor());
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(OPEN, false)
                .withProperty(POWERED, false)
                .withProperty(IN_WALL, false)
        );
        this.setCreativeTab(CreativeTabs.tabRedstone);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        EnumFacing.Axis var4 = par0.getValue(FACING).getAxis();
        if (var4 == EnumFacing.Axis.Z
                && (
                    par1.getBlockState(par2.west()).getBlock() == Blocks.cobblestone_wall
                        || par1.getBlockState(par2.east()).getBlock() == Blocks.cobblestone_wall
                )
            || var4 == EnumFacing.Axis.X
                && (
                    par1.getBlockState(par2.north()).getBlock() == Blocks.cobblestone_wall
                        || par1.getBlockState(par2.south()).getBlock() == Blocks.cobblestone_wall
                )) {
            par0 = par0.withProperty(IN_WALL, true);
        }

        return par0;
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return par0.getBlockState(par1.down()).getBlock().getMaterial().isSolid()
            ? super.canPlaceBlockAt(par0, par1)
            : false;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        if (par2.getValue(OPEN)) {
            return null;
        }

        EnumFacing.Axis var4 = par2.getValue(FACING).getAxis();
        return var4 == EnumFacing.Axis.Z
            ? new AxisAlignedBB(
                par1.getX(),
                par1.getY(),
                par1.getZ() + 0.375F,
                par1.getX() + 1,
                par1.getY() + 1.5F,
                par1.getZ() + 0.625F
            )
            : new AxisAlignedBB(
                par1.getX() + 0.375F,
                par1.getY(),
                par1.getZ(),
                par1.getX() + 0.625F,
                par1.getY() + 1.5F,
                par1.getZ() + 1
            );
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        EnumFacing.Axis var3 = par0.getBlockState(par1).getValue(FACING).getAxis();
        if (var3 == EnumFacing.Axis.Z) {
            this.setBlockBounds(0.0F, 0.0F, 0.375F, 1.0F, 1.0F, 0.625F);
        } else {
            this.setBlockBounds(0.375F, 0.0F, 0.0F, 0.625F, 1.0F, 1.0F);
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
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return par0.getBlockState(par1).getValue(OPEN);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState()
            .withProperty(FACING, par7.getHorizontalFacing())
            .withProperty(OPEN, false)
            .withProperty(POWERED, false)
            .withProperty(IN_WALL, false);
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
        if (par2.getValue(OPEN)) {
            par2 = par2.withProperty(OPEN, false);
            par0.setBlockState(par1, par2, 2);
        } else {
            EnumFacing var9 = EnumFacing.fromAngle(par3.rotationYaw);
            if (par2.getValue(FACING) == var9.getOpposite()) {
                par2 = par2.withProperty(FACING, var9);
            }

            par2 = par2.withProperty(OPEN, true);
            par0.setBlockState(par1, par2, 2);
        }

        par0.playAuxSFXAtEntity(par3, par2.getValue(OPEN) ? 1003 : 1006, par1, 0);
        return true;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!par0.isRemote) {
            boolean var5 = par0.isBlockPowered(par1);
            if (var5 || par3.canProvidePower()) {
                if (var5 && !par2.getValue(OPEN) && !par2.getValue(POWERED)) {
                    par0.setBlockState(par1, par2.withProperty(OPEN, true).withProperty(POWERED, true), 2);
                    par0.playAuxSFXAtEntity((EntityPlayer)null, 1003, par1, 0);
                } else if (!var5 && par2.getValue(OPEN) && par2.getValue(POWERED)) {
                    par0.setBlockState(par1, par2.withProperty(OPEN, false).withProperty(POWERED, false), 2);
                    par0.playAuxSFXAtEntity((EntityPlayer)null, 1006, par1, 0);
                } else if (var5 != par2.getValue(POWERED)) {
                    par0.setBlockState(par1, par2.withProperty(POWERED, var5), 2);
                }
            }
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return true;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, EnumFacing.getHorizontal(par0))
            .withProperty(OPEN, (par0 & 4) != 0)
            .withProperty(POWERED, (par0 & 8) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getHorizontalIndex();
        if (par0.getValue(POWERED)) {
            var2 |= 8;
        }

        if (par0.getValue(OPEN)) {
            var2 |= 4;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, OPEN, POWERED, IN_WALL);
    }
}
