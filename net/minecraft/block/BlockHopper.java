package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockHopper extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", new Predicate<EnumFacing>() {
        public boolean apply(EnumFacing par0) {
            return par0 != EnumFacing.UP;
        }
    });
    public static final PropertyBool ENABLED = PropertyBool.create("enabled");

    public BlockHopper() {
        super(Material.iron, MapColor.stoneColor);
        this.setDefaultState(
            this.blockState.getBaseState().withProperty(FACING, EnumFacing.DOWN).withProperty(ENABLED, true)
        );
        this.setCreativeTab(CreativeTabs.tabRedstone);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.625F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        float var7 = 0.125F;
        this.setBlockBounds(0.0F, 0.0F, 0.0F, var7, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var7);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(1.0F - var7, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(0.0F, 0.0F, 1.0F - var7, 1.0F, 1.0F, 1.0F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        EnumFacing var9 = par2.getOpposite();
        if (var9 == EnumFacing.UP) {
            var9 = EnumFacing.DOWN;
        }

        return this.getDefaultState().withProperty(FACING, var9).withProperty(ENABLED, true);
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityHopper();
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        super.onBlockPlacedBy(par0, par1, par2, par3, par4);
        if (par4.hasDisplayName()) {
            TileEntity var6 = par0.getTileEntity(par1);
            if (var6 instanceof TileEntityHopper) {
                ((TileEntityHopper)var6).setCustomName(par4.getDisplayName());
            }
        }
    }

    @Override
    public void onBlockAdded(World par0, BlockPos par1, IBlockState par2) {
        this.updateState(par0, par1, par2);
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
        if (par0.isRemote) {
            return true;
        }

        TileEntity var9 = par0.getTileEntity(par1);
        if (var9 instanceof TileEntityHopper) {
            par3.displayGUIChest((TileEntityHopper)var9);
            par3.triggerAchievement(StatList.field_181732_P);
        }

        return true;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        this.updateState(par0, par1, par2);
    }

    private void updateState(World par0, BlockPos par1, IBlockState par2) {
        boolean var4 = !par0.isBlockPowered(par1);
        if (var4 != par2.getValue(ENABLED)) {
            par0.setBlockState(par1, par2.withProperty(ENABLED, var4), 4);
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        if (var4 instanceof TileEntityHopper) {
            InventoryHelper.dropInventoryItems(par0, par1, (TileEntityHopper)var4);
            par0.updateComparatorOutputLevel(par1, this);
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return true;
    }

    public static EnumFacing getFacing(int par0) {
        return EnumFacing.getFront(par0 & 7);
    }

    public static boolean isEnabled(int par0) {
        return (par0 & 8) != 8;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        return Container.calcRedstone(par0.getTileEntity(par1));
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT_MIPPED;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(FACING, getFacing(par0)).withProperty(ENABLED, isEnabled(par0));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getIndex();
        if (!par0.getValue(ENABLED)) {
            var2 |= 8;
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, ENABLED);
    }
}
