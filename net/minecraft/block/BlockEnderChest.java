package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class BlockEnderChest extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);

    protected BlockEnderChest() {
        super(Material.rock);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setBlockBounds(0.0625F, 0.0F, 0.0625F, 0.9375F, 0.875F, 0.9375F);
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
    public int getRenderType() {
        return 2;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.obsidian);
    }

    @Override
    public int quantityDropped(Random par0) {
        return 8;
    }

    @Override
    protected boolean canSilkHarvest() {
        return true;
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return this.getDefaultState().withProperty(FACING, par7.getHorizontalFacing().getOpposite());
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        par0.setBlockState(par1, par2.withProperty(FACING, par3.getHorizontalFacing().getOpposite()), 2);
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
        InventoryEnderChest var9 = par3.getInventoryEnderChest();
        TileEntity var10 = par0.getTileEntity(par1);
        if (var9 == null || !(var10 instanceof TileEntityEnderChest)) {
            return true;
        }

        if (par0.getBlockState(par1.up()).getBlock().isNormalCube()) {
            return true;
        }

        if (par0.isRemote) {
            return true;
        }

        var9.setChestTileEntity((TileEntityEnderChest)var10);
        par3.displayGUIChest(var9);
        par3.triggerAchievement(StatList.field_181738_V);
        return true;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityEnderChest();
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        for (int var5 = 0; var5 < 3; var5++) {
            int var6 = par3.nextInt(2) * 2 - 1;
            int var7 = par3.nextInt(2) * 2 - 1;
            double var8 = par1.getX() + 0.5 + 0.25 * var6;
            double var10 = par1.getY() + par3.nextFloat();
            double var12 = par1.getZ() + 0.5 + 0.25 * var7;
            double var14 = par3.nextFloat() * var6;
            double var16 = (par3.nextFloat() - 0.5) * 0.125;
            double var18 = par3.nextFloat() * var7;
            par0.spawnParticle(EnumParticleTypes.PORTAL, var8, var10, var12, var14, var16, var18);
        }
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        EnumFacing var2 = EnumFacing.getFront(par0);
        if (var2.getAxis() == EnumFacing.Axis.Y) {
            var2 = EnumFacing.NORTH;
        }

        return this.getDefaultState().withProperty(FACING, var2);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(FACING).getIndex();
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING);
    }
}
