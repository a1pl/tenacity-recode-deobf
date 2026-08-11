package net.minecraft.block;

import com.google.common.base.Predicate;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockStem extends BlockBush implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 7);
    public static final PropertyDirection FACING = PropertyDirection.create("facing", new Predicate<EnumFacing>() {
        public boolean apply(EnumFacing par0) {
            return par0 != EnumFacing.DOWN;
        }
    });
    private final Block crop;

    protected BlockStem(Block par0) {
        this.setDefaultState(this.blockState.getBaseState().withProperty(AGE, 0).withProperty(FACING, EnumFacing.UP));
        this.crop = par0;
        this.setTickRandomly(true);
        float var2 = 0.125F;
        this.setBlockBounds(0.5F - var2, 0.0F, 0.5F - var2, 0.5F + var2, 0.25F, 0.5F + var2);
        this.setCreativeTab((CreativeTabs)null);
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        par0 = par0.withProperty(FACING, EnumFacing.UP);

        for (EnumFacing var5 : EnumFacing.Plane.HORIZONTAL) {
            if (par1.getBlockState(par2.offset(var5)).getBlock() == this.crop) {
                par0 = par0.withProperty(FACING, var5);
                break;
            }
        }

        return par0;
    }

    @Override
    protected boolean canPlaceBlockOn(Block par0) {
        return par0 == Blocks.farmland;
    }

    @Override
    public void updateTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        super.updateTick(par0, par1, par2, par3);
        if (par0.getLightFromNeighbors(par1.up()) >= 9) {
            float var5 = BlockCrops.getGrowthChance(this, par0, par1);
            if (par3.nextInt((int)(25.0F / var5) + 1) == 0) {
                int var6 = par2.getValue(AGE);
                if (var6 < 7) {
                    par2 = par2.withProperty(AGE, var6 + 1);
                    par0.setBlockState(par1, par2, 2);
                } else {
                    for (EnumFacing var8 : EnumFacing.Plane.HORIZONTAL) {
                        if (par0.getBlockState(par1.offset(var8)).getBlock() == this.crop) {
                            return;
                        }
                    }

                    par1 = par1.offset(EnumFacing.Plane.HORIZONTAL.random(par3));
                    Block var11 = par0.getBlockState(par1.down()).getBlock();
                    if (par0.getBlockState(par1).getBlock().blockMaterial == Material.air
                        && (var11 == Blocks.farmland || var11 == Blocks.dirt || var11 == Blocks.grass)) {
                        par0.setBlockState(par1, this.crop.getDefaultState());
                    }
                }
            }
        }
    }

    public void growStem(World par0, BlockPos par1, IBlockState par2) {
        int var4 = par2.getValue(AGE) + MathHelper.getRandomIntegerInRange(par0.rand, 2, 5);
        par0.setBlockState(par1, par2.withProperty(AGE, Math.min(7, var4)), 2);
    }

    @Override
    public int getRenderColor(IBlockState par0) {
        if (par0.getBlock() != this) {
            return super.getRenderColor(par0);
        }

        int var2 = par0.getValue(AGE);
        int var3 = var2 * 32;
        int var4 = 255 - var2 * 8;
        int var5 = var2 * 4;
        return var3 << 16 | var4 << 8 | var5;
    }

    @Override
    public int colorMultiplier(IBlockAccess par0, BlockPos par1, int par2) {
        return this.getRenderColor(par0.getBlockState(par1));
    }

    @Override
    public void setBlockBoundsForItemRender() {
        float var1 = 0.125F;
        this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 0.25F, 0.5F + var1);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.maxY = (par0.getBlockState(par1).getValue(AGE) * 2 + 2) / 16.0F;
        float var3 = 0.125F;
        this.setBlockBounds(0.5F - var3, 0.0F, 0.5F - var3, 0.5F + var3, (float)this.maxY, 0.5F + var3);
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
        super.dropBlockAsItemWithChance(par0, par1, par2, par3, par4);
        if (!par0.isRemote) {
            Item var6 = this.getSeedItem();
            if (var6 != null) {
                int var7 = par2.getValue(AGE);

                for (int var8 = 0; var8 < 3; var8++) {
                    if (par0.rand.nextInt(15) <= var7) {
                        spawnAsEntity(par0, par1, new ItemStack(var6));
                    }
                }
            }
        }
    }

    protected Item getSeedItem() {
        return this.crop == Blocks.pumpkin
            ? Items.pumpkin_seeds
            : (this.crop == Blocks.melon_block ? Items.melon_seeds : null);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return null;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        Item var3 = this.getSeedItem();
        return var3 != null ? var3 : null;
    }

    @Override
    public boolean canGrow(World par0, BlockPos par1, IBlockState par2, boolean par3) {
        return par2.getValue(AGE) != 7;
    }

    @Override
    public boolean canUseBonemeal(World par0, Random par1, BlockPos par2, IBlockState par3) {
        return true;
    }

    @Override
    public void grow(World par0, Random par1, BlockPos par2, IBlockState par3) {
        this.growStem(par0, par2, par3);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(AGE, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(AGE);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, AGE, FACING);
    }
}
