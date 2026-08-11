package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockButton extends Block {
    public static final PropertyDirection FACING = PropertyDirection.create("facing");
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    private final boolean wooden;

    protected BlockButton(boolean par0) {
        super(Material.circuits);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH).withProperty(POWERED, false)
        );
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabRedstone);
        this.wooden = par0;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public int tickRate(World par0) {
        return this.wooden ? 30 : 20;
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
    public boolean canPlaceBlockOnSide(World par0, BlockPos par1, EnumFacing par2) {
        return func_181088_a(par0, par1, par2.getOpposite());
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        for (EnumFacing var6 : EnumFacing.values()) {
            if (func_181088_a(par0, par1, var6)) {
                return true;
            }
        }

        return false;
    }

    protected static boolean func_181088_a(World par0, BlockPos par1, EnumFacing par2) {
        BlockPos var3 = par1.offset(par2);
        return par2 == EnumFacing.DOWN
            ? World.doesBlockHaveSolidTopSurface(par0, var3)
            : par0.getBlockState(var3).getBlock().isNormalCube();
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return func_181088_a(par0, par1, par2.getOpposite())
            ? this.getDefaultState().withProperty(FACING, par2).withProperty(POWERED, false)
            : this.getDefaultState().withProperty(FACING, EnumFacing.DOWN).withProperty(POWERED, false);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (this.checkForDrop(par0, par1, par2) && !func_181088_a(par0, par1, par2.getValue(FACING).getOpposite())) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
        }
    }

    private boolean checkForDrop(World par0, BlockPos par1, IBlockState par2) {
        if (this.canPlaceBlockAt(par0, par1)) {
            return true;
        }

        this.dropBlockAsItem(par0, par1, par2, 0);
        par0.setBlockToAir(par1);
        return false;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.updateBlockBounds(par0.getBlockState(par1));
    }

    private void updateBlockBounds(IBlockState par0) {
        EnumFacing var2 = par0.getValue(FACING);
        boolean var3 = par0.getValue(POWERED);
        float var4 = 0.25F;
        float var5 = 0.375F;
        float var6 = (var3 ? 1 : 2) / 16.0F;
        float var7 = 0.125F;
        float var8 = 0.1875F;
        switch (var2) {
            case EAST:
                this.setBlockBounds(0.0F, 0.375F, 0.3125F, var6, 0.625F, 0.6875F);
                break;
            case WEST:
                this.setBlockBounds(1.0F - var6, 0.375F, 0.3125F, 1.0F, 0.625F, 0.6875F);
                break;
            case SOUTH:
                this.setBlockBounds(0.3125F, 0.375F, 0.0F, 0.6875F, 0.625F, var6);
                break;
            case NORTH:
                this.setBlockBounds(0.3125F, 0.375F, 1.0F - var6, 0.6875F, 0.625F, 1.0F);
                break;
            case UP:
                this.setBlockBounds(0.3125F, 0.0F, 0.375F, 0.6875F, 0.0F + var6, 0.625F);
                break;
            case DOWN:
                this.setBlockBounds(0.3125F, 1.0F - var6, 0.375F, 0.6875F, 1.0F, 0.625F);
        }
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
        if (par2.getValue(POWERED)) {
            return true;
        }

        par0.setBlockState(par1, par2.withProperty(POWERED, true), 3);
        par0.markBlockRangeForRenderUpdate(par1, par1);
        par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, "random.click", 0.3F, 0.6F);
        this.notifyNeighbors(par0, par1, par2.getValue(FACING));
        par0.scheduleUpdate(par1, this, this.tickRate(par0));
        return true;
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        if (par2.getValue(POWERED)) {
            this.notifyNeighbors(par0, par1, par2.getValue(FACING));
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par2.getValue(POWERED) ? 15 : 0;
    }

    @Override
    public int getStrongPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return !par2.getValue(POWERED) ? 0 : (par2.getValue(FACING) == par3 ? 15 : 0);
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public void randomTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!par0.isRemote && par2.getValue(POWERED)) {
            if (this.wooden) {
                this.checkForArrows(par0, par1, par2);
            } else {
                par0.setBlockState(par1, par2.withProperty(POWERED, false));
                this.notifyNeighbors(par0, par1, par2.getValue(FACING));
                par0.playSoundEffect(
                    par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, "random.click", 0.3F, 0.5F
                );
                par0.markBlockRangeForRenderUpdate(par1, par1);
            }
        }
    }

    @Override
    public void setBlockBoundsForItemRender() {
        float var1 = 0.1875F;
        float var2 = 0.125F;
        float var3 = 0.125F;
        this.setBlockBounds(0.5F - var1, 0.5F - var2, 0.5F - var3, 0.5F + var1, 0.5F + var2, 0.5F + var3);
    }

    @Override
    public void onEntityCollidedWithBlock(World par0, BlockPos par1, IBlockState par2, Entity par3) {
        if (!par0.isRemote && this.wooden && !par2.getValue(POWERED)) {
            this.checkForArrows(par0, par1, par2);
        }
    }

    private void checkForArrows(World par0, BlockPos par1, IBlockState par2) {
        this.updateBlockBounds(par2);
        List var4 = par0.getEntitiesWithinAABB(
            EntityArrow.class,
            new AxisAlignedBB(
                par1.getX() + this.minX,
                par1.getY() + this.minY,
                par1.getZ() + this.minZ,
                par1.getX() + this.maxX,
                par1.getY() + this.maxY,
                par1.getZ() + this.maxZ
            )
        );
        boolean var5 = !var4.isEmpty();
        boolean var6 = par2.getValue(POWERED);
        if (var5 && !var6) {
            par0.setBlockState(par1, par2.withProperty(POWERED, true));
            this.notifyNeighbors(par0, par1, par2.getValue(FACING));
            par0.markBlockRangeForRenderUpdate(par1, par1);
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, "random.click", 0.3F, 0.6F);
        }

        if (!var5 && var6) {
            par0.setBlockState(par1, par2.withProperty(POWERED, false));
            this.notifyNeighbors(par0, par1, par2.getValue(FACING));
            par0.markBlockRangeForRenderUpdate(par1, par1);
            par0.playSoundEffect(par1.getX() + 0.5, par1.getY() + 0.5, par1.getZ() + 0.5, "random.click", 0.3F, 0.5F);
        }

        if (var5) {
            par0.scheduleUpdate(par1, this, this.tickRate(par0));
        }
    }

    private void notifyNeighbors(World par0, BlockPos par1, EnumFacing par2) {
        par0.notifyNeighborsOfStateChange(par1, this);
        par0.notifyNeighborsOfStateChange(par1.offset(par2.getOpposite()), this);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        EnumFacing var2;
        switch (par0 & 7) {
            case 0:
                var2 = EnumFacing.DOWN;
                break;
            case 1:
                var2 = EnumFacing.EAST;
                break;
            case 2:
                var2 = EnumFacing.WEST;
                break;
            case 3:
                var2 = EnumFacing.SOUTH;
                break;
            case 4:
                var2 = EnumFacing.NORTH;
                break;
            case 5:
            default:
                var2 = EnumFacing.UP;
        }

        return this.getDefaultState().withProperty(FACING, var2).withProperty(POWERED, (par0 & 8) > 0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        byte var2;
        switch ((EnumFacing)par0.getValue(FACING)) {
            case EAST:
                var2 = 1;
                break;
            case WEST:
                var2 = 2;
                break;
            case SOUTH:
                var2 = 3;
                break;
            case NORTH:
                var2 = 4;
                break;
            case UP:
            default:
                var2 = 5;
                break;
            case DOWN:
                var2 = 0;
        }

        if (par0.getValue(POWERED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, POWERED);
    }
}
