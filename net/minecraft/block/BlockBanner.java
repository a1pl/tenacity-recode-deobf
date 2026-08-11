package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockBanner extends BlockContainer {
    public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
    public static final PropertyInteger ROTATION = PropertyInteger.create("rotation", 0, 15);

    protected BlockBanner() {
        super(Material.wood);
        float var1 = 0.25F;
        float var2 = 1.0F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, var2, 0.5F + var1);
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.banner.white.name");
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(World par0, BlockPos par1) {
        this.setBlockBoundsBasedOnState(par0, par1);
        return super.getSelectedBoundingBox(par0, par1);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public boolean isPassable(IBlockAccess par0, BlockPos par1) {
        return true;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean canSpawnInBlock() {
        return true;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityBanner();
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.banner;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.banner;
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        TileEntity var6 = par0.getTileEntity(par1);
        if (var6 instanceof TileEntityBanner) {
            ItemStack var7 = new ItemStack(Items.banner, 1, ((TileEntityBanner)var6).getBaseColor());
            NBTTagCompound var8 = new NBTTagCompound();
            var6.writeToNBT(var8);
            var8.removeTag("x");
            var8.removeTag("y");
            var8.removeTag("z");
            var8.removeTag("id");
            var7.setTagInfo("BlockEntityTag", var8);
            spawnAsEntity(par0, par1, var7);
        } else {
            super.dropBlockAsItemWithChance(par0, par1, par2, par3, par4);
        }
    }

    @Override
    public boolean canPlaceBlockAt(World par0, BlockPos par1) {
        return !this.hasInvalidNeighbor(par0, par1) && super.canPlaceBlockAt(par0, par1);
    }

    @Override
    public void harvestBlock(World par0, EntityPlayer par1, BlockPos par2, IBlockState par3, TileEntity par4) {
        if (par4 instanceof TileEntityBanner) {
            TileEntityBanner var6 = (TileEntityBanner)par4;
            ItemStack var7 = new ItemStack(Items.banner, 1, ((TileEntityBanner)par4).getBaseColor());
            NBTTagCompound var8 = new NBTTagCompound();
            TileEntityBanner.setBaseColorAndPatterns(var8, var6.getBaseColor(), var6.getPatterns());
            var7.setTagInfo("BlockEntityTag", var8);
            spawnAsEntity(par0, par2, var7);
        } else {
            super.harvestBlock(par0, par1, par2, par3, (TileEntity)null);
        }
    }

    public static class BlockBannerHanging extends BlockBanner {
        public BlockBannerHanging() {
            this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH));
        }

        @Override
        public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
            EnumFacing var3 = par0.getBlockState(par1).getValue(FACING);
            float var4 = 0.0F;
            float var5 = 0.78125F;
            float var6 = 0.0F;
            float var7 = 1.0F;
            float var8 = 0.125F;
            this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
            switch (var3) {
                case NORTH:
                default:
                    this.setBlockBounds(var6, var4, 1.0F - var8, var7, var5, 1.0F);
                    break;
                case SOUTH:
                    this.setBlockBounds(var6, var4, 0.0F, var7, var5, var8);
                    break;
                case WEST:
                    this.setBlockBounds(1.0F - var8, var4, var6, 1.0F, var5, var7);
                    break;
                case EAST:
                    this.setBlockBounds(0.0F, var4, var6, var8, var5, var7);
            }
        }

        @Override
        public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
            EnumFacing var5 = par2.getValue(FACING);
            if (!par0.getBlockState(par1.offset(var5.getOpposite())).getBlock().getMaterial().isSolid()) {
                this.dropBlockAsItem(par0, par1, par2, 0);
                par0.setBlockToAir(par1);
            }

            super.onNeighborBlockChange(par0, par1, par2, par3);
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

    public static class BlockBannerStanding extends BlockBanner {
        public BlockBannerStanding() {
            this.setDefaultState(this.blockState.getBaseState().withProperty(ROTATION, 0));
        }

        @Override
        public void onNeighborBlockChange(World par0, BlockPos par1, IBlockState par2, Block par3) {
            if (!par0.getBlockState(par1.down()).getBlock().getMaterial().isSolid()) {
                this.dropBlockAsItem(par0, par1, par2, 0);
                par0.setBlockToAir(par1);
            }

            super.onNeighborBlockChange(par0, par1, par2, par3);
        }

        @Override
        public IBlockState getStateFromMeta(int par0) {
            return this.getDefaultState().withProperty(ROTATION, par0);
        }

        @Override
        public int getMetaFromState(IBlockState par0) {
            return par0.getValue(ROTATION);
        }

        @Override
        protected BlockState createBlockState() {
            return new BlockState(this, ROTATION);
        }
    }
}
