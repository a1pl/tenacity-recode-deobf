package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockCocoa extends BlockDirectional implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 2);

    public BlockCocoa() {
        super(Material.plants);
        this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH).withProperty(AGE, 0));
        this.setTickRandomly(true);
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (!this.canBlockStay(par0, par1, par2)) {
            this.dropBlock(par0, par1, par2);
        } else if (par0.rand.nextInt(5) == 0) {
            int var5 = par2.getValue(AGE);
            if (var5 < 2) {
                par0.setBlockState(par1, par2.withProperty(AGE, var5 + 1), 2);
            }
        }
    }

    public boolean canBlockStay(World par0, BlockPos par1, IBlockState par2) {
        par1 = par1.offset(par2.getValue(FACING));
        IBlockState var4 = par0.getBlockState(par1);
        return var4.getBlock() == Blocks.log && var4.getValue(BlockPlanks.VARIANT) == BlockPlanks.EnumType.JUNGLE;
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
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getCollisionBoundingBox(par0, par1, par2);
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getSelectedBoundingBox(par0, par1);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        IBlockState var3 = par0.getBlockState(par1);
        EnumFacing var4 = var3.getValue(FACING);
        int var5 = var3.getValue(AGE);
        int var6 = 4 + var5 * 2;
        int var7 = 5 + var5 * 2;
        float var8 = var6 / 2.0F;
        switch (var4) {
            case SOUTH:
                this.setBlockBounds(
                    (8.0F - var8) / 16.0F,
                    (12.0F - var7) / 16.0F,
                    (15.0F - var6) / 16.0F,
                    (8.0F + var8) / 16.0F,
                    0.75F,
                    0.9375F
                );
                break;
            case NORTH:
                this.setBlockBounds(
                    (8.0F - var8) / 16.0F,
                    (12.0F - var7) / 16.0F,
                    0.0625F,
                    (8.0F + var8) / 16.0F,
                    0.75F,
                    (1.0F + var6) / 16.0F
                );
                break;
            case WEST:
                this.setBlockBounds(
                    0.0625F,
                    (12.0F - var7) / 16.0F,
                    (8.0F - var8) / 16.0F,
                    (1.0F + var6) / 16.0F,
                    0.75F,
                    (8.0F + var8) / 16.0F
                );
                break;
            case EAST:
                this.setBlockBounds(
                    (15.0F - var6) / 16.0F,
                    (12.0F - var7) / 16.0F,
                    (8.0F - var8) / 16.0F,
                    0.9375F,
                    0.75F,
                    (8.0F + var8) / 16.0F
                );
        }
    }

    @Override
    public void onBlockPlacedBy(World par0, BlockPos par1, IBlockState par2, EntityLivingBase par3, ItemStack par4) {
        EnumFacing var6 = EnumFacing.fromAngle(par3.rotationYaw);
        par0.setBlockState(par1, par2.withProperty(FACING, var6), 2);
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        if (!par2.getAxis().isHorizontal()) {
            par2 = EnumFacing.NORTH;
        }

        return this.getDefaultState().withProperty(FACING, par2.getOpposite()).withProperty(AGE, 0);
    }

    @Override
    public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
        if (!this.canBlockStay(par0, par1, par2)) {
            this.dropBlock(par0, par1, par2);
        }
    }

    private void dropBlock(World par0, BlockPos par1, IBlockState par2) {
        par0.setBlockState(par1, Blocks.air.getDefaultState(), 3);
        this.dropBlockAsItem(par0, par1, par2, 0);
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        int var6 = par2.getValue(AGE);
        byte var7 = 1;
        if (var6 >= 2) {
            var7 = 3;
        }

        for (int var8 = 0; var8 < var7; var8++) {
            spawnAsEntity(par0, par1, new ItemStack(Items.dye, 1, EnumDyeColor.BROWN.getDyeDamage()));
        }
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.dye;
    }

    @Override
    public int getDamageValue(World par0, BlockPos par1) {
        return EnumDyeColor.BROWN.getDyeDamage();
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return par2.getValue(AGE) < 2;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return true;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        par0.setBlockState(par2, par3.withProperty(AGE, par3.getValue(AGE) + 1), 2);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.CUTOUT;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, EnumFacing.getHorizontal(par0))
            .withProperty(AGE, (par0 & 15) >> 2);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getHorizontalIndex();
        return var2 | par0.getValue(AGE) << 2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, AGE);
    }
}
