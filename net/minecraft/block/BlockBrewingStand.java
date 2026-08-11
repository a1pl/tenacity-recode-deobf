package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class BlockBrewingStand extends BlockContainer {
    public static final PropertyBool[] HAS_BOTTLE = new PropertyBool[]{
        PropertyBool.create("has_bottle_0"), PropertyBool.create("has_bottle_1"), PropertyBool.create("has_bottle_2")
    };

    public BlockBrewingStand() {
        super(Material.iron);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(HAS_BOTTLE[0], false)
                .withProperty(HAS_BOTTLE[1], false)
                .withProperty(HAS_BOTTLE[2], false)
        );
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.brewingStand.name");
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityBrewingStand();
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public void addCollisionBoxesToList(
        World par0, BlockPos par1, IBlockState par2, AxisAlignedBB par3, List<AxisAlignedBB> par4, Entity par5
    ) {
        this.setBlockBounds(0.4375F, 0.0F, 0.4375F, 0.5625F, 0.875F, 0.5625F);
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
        this.setBlockBoundsForItemRender();
        super.addCollisionBoxesToList(par0, par1, par2, par3, par4, par5);
    }

    @Override
    public void setBlockBoundsForItemRender() {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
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
        if (var9 instanceof TileEntityBrewingStand) {
            par3.displayGUIChest((TileEntityBrewingStand)var9);
            par3.triggerAchievement(StatList.field_181729_M);
        }

        return true;
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        if (par4.hasDisplayName()) {
            TileEntity var6 = par0.getTileEntity(par1);
            if (var6 instanceof TileEntityBrewingStand) {
                ((TileEntityBrewingStand)var6).setName(par4.getDisplayName());
            }
        }
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        double var5 = par1.getX() + 0.4F + par3.nextFloat() * 0.2F;
        double var7 = par1.getY() + 0.7F + par3.nextFloat() * 0.3F;
        double var9 = par1.getZ() + 0.4F + par3.nextFloat() * 0.2F;
        par0.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, var5, var7, var9, 0.0, 0.0, 0.0);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        TileEntity var4 = par0.getTileEntity(par1);
        if (var4 instanceof TileEntityBrewingStand) {
            InventoryHelper.dropInventoryItems(par0, par1, (TileEntityBrewingStand)var4);
        }

        super.breakBlock(par0, par1, par2);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.brewing_stand;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.brewing_stand;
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
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        IBlockState var2 = this.getDefaultState();

        for (int var3 = 0; var3 < 3; var3++) {
            var2 = var2.withProperty(HAS_BOTTLE[var3], (par0 & 1 << var3) > 0);
        }

        return var2;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;

        for (int var3 = 0; var3 < 3; var3++) {
            if (par0.getValue(HAS_BOTTLE[var3])) {
                var2 |= 1 << var3;
            }
        }

        return var2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, HAS_BOTTLE[0], HAS_BOTTLE[1], HAS_BOTTLE[2]);
    }
}
