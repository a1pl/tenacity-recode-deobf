package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockSnow extends Block {
    public static final PropertyInteger LAYERS = PropertyInteger.create("layers", 1, 8);

    protected BlockSnow() {
        super(Material.snow);
        this.setDefaultState(this.blockState.getBaseState().withProperty(LAYERS, 1));
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F);
        this.setTickRandomly(true);
        this.setCreativeTab(CreativeTabs.tabDecorations);
        this.setBlockBoundsForItemRender();
    }

    @Override
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return par0.getBlockState(par1).getValue(LAYERS) < 5;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        int var4 = par2.getValue(LAYERS) - 1;
        float var5 = 0.125F;
        return new AxisAlignedBB(
            par1.getX() + this.minX,
            par1.getY() + this.minY,
            par1.getZ() + this.minZ,
            par1.getX() + this.maxX,
            par1.getY() + var4 * var5,
            par1.getZ() + this.maxZ
        );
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
    public void setBlockBoundsForItemRender() {
        this.getBoundsForLayers(0);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        this.getBoundsForLayers(var3.getValue(LAYERS));
    }

    protected void getBoundsForLayers(int par0) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, par0 / 8.0F, 1.0F);
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1.down());
        Block var4 = var3.getBlock();
        return var4 != Blocks.ice && var4 != Blocks.packed_ice
            ? (
                var4.getMaterial() == Material.leaves
                    ? true
                    : (
                        var4 == this && var3.getValue(LAYERS) >= 7
                            ? true
                            : var4.isOpaqueCube() && var4.blockMaterial.blocksMovement()
                    )
            )
            : false;
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        this.checkAndDropBlock(par0, par1, par2);
    }

    private boolean checkAndDropBlock(World par0, BlockPos par1, IBlockState par2) {
        if (!this.canPlaceBlockAt(par0, par1)) {
            this.dropBlockAsItem(par0, par1, par2, 0);
            par0.setBlockToAir(par1);
            return false;
        } else {
            return true;
        }
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        spawnAsEntity(par0, par2, new ItemStack(Items.snowball, par3.getValue(LAYERS) + 1, 0));
        par0.setBlockToAir(par2);
        par1.triggerAchievement(StatList.mineBlockStatArray[Block.getIdFromBlock(this)]);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.snowball;
    }

    @Override
    public int quantityDropped(Random par0) {
        return 0;
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (par0.getLightFor(EnumSkyBlock.BLOCK, par1) > 11) {
            this.dropBlockAsItem(par0, par1, par0.getBlockState(par1), 0);
            par0.setBlockToAir(par1);
        }
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess par0, BlockPos par1, EnumFacing par2) {
        return par2 == EnumFacing.UP ? true : super.shouldSideBeRendered(par0, par1, par2);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(LAYERS, (par0 & 7) + 1);
    }

    @Override
    public boolean isReplaceable(World par0, BlockPos par1) {
        return par0.getBlockState(par1).getValue(LAYERS) == 1;
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(LAYERS) - 1;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, LAYERS);
    }
}
