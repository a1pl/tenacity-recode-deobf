package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCake extends Block {
    public static final PropertyInteger BITES = PropertyInteger.create("bites", 0, 6);

    protected BlockCake() {
        super(Material.cake);
        this.setDefaultState(this.blockState.getBaseState().withProperty(BITES, 0));
        this.setTickRandomly(true);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        float var3 = 0.0625F;
        float var4 = (1 + par0.getBlockState(par1).getValue(BITES) * 2) / 16.0F;
        float var5 = 0.5F;
        this.setBlockBounds(var4, 0.0F, var3, 1.0F - var3, var5, 1.0F - var3);
    }

    @Override
    public void setBlockBoundsForItemRender() {
        float var1 = 0.0625F;
        float var2 = 0.5F;
        this.setBlockBounds(var1, 0.0F, var1, 1.0F - var1, var2, 1.0F - var1);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        float var4 = 0.0625F;
        float var5 = (1 + par2.getValue(BITES) * 2) / 16.0F;
        float var6 = 0.5F;
        return new AxisAlignedBB(
            par1.getX() + var5,
            par1.getY(),
            par1.getZ() + var4,
            par1.getX() + 1 - var4,
            par1.getY() + var6,
            par1.getZ() + 1 - var4
        );
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        return this.getCollisionBoundingBox(par0, par1, par0.getBlockState(par1));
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
        this.eatCake(par0, par1, par2, par3);
        return true;
    }

    @Override
    public void onBlockClicked(World par0, BlockPos par1, EntityPlayer par2) {
        this.eatCake(par0, par1, par0.getBlockState(par1), par2);
    }

    private void eatCake(World par0, BlockPos par1, IBlockState par2, EntityPlayer par3) {
        if (par3.canEat(false)) {
            par3.triggerAchievement(StatList.field_181724_H);
            par3.getFoodStats().addStats(2, 0.1F);
            int var5 = par2.getValue(BITES);
            if (var5 < 6) {
                par0.setBlockState(par1, par2.withProperty(BITES, var5 + 1), 3);
            } else {
                par0.setBlockToAir(par1);
            }
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return super.canPlaceBlockAt(par0, par1) ? this.canBlockStay(par0, par1) : false;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!this.canBlockStay(par0, par1)) {
            par0.setBlockToAir(par1);
        }
    }

    private boolean canBlockStay(World par0, BlockPos par1) {
        return par0.getBlockState(par1.down()).getBlock().getMaterial().isSolid();
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.cake;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(BITES, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(BITES);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, BITES);
    }

    @Override
    public int getComparatorInputOverride(World par0, BlockPos par1) {
        return (7 - par0.getBlockState(par1).getValue(BITES)) * 2;
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }
}
