package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityDaylightDetector;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockDaylightDetector extends BlockContainer {
    public static final PropertyInteger POWER = PropertyInteger.create("power", 0, 15);
    private final boolean inverted;

    public BlockDaylightDetector(boolean par0) {
        super(Material.wood);
        this.inverted = par0;
        this.setDefaultState(this.blockState.getBaseState().withProperty(POWER, 0));
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.375F, 1.0F);
        this.setCreativeTab(CreativeTabs.tabRedstone);
        this.setHardness(0.2F);
        this.setStepSound(soundTypeWood);
        this.setUnlocalizedName("daylightDetector");
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess par0, BlockPos par1) {
        this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.375F, 1.0F);
    }

    @Override
    public int getWeakPower(IBlockAccess par0, BlockPos par1, IBlockState par2, EnumFacing par3) {
        return par2.getValue(POWER);
    }

    public void updatePower(World par0, BlockPos par1) {
        if (!par0.provider.getHasNoSky()) {
            IBlockState var3 = par0.getBlockState(par1);
            int var4 = par0.getLightFor(EnumSkyBlock.SKY, par1) - par0.getSkylightSubtracted();
            float var5 = par0.getCelestialAngleRadians(1.0F);
            float var6 = var5 < (float) Math.PI ? 0.0F : (float) (Math.PI * 2);
            var5 += (var6 - var5) * 0.2F;
            var4 = Math.round(var4 * MathHelper.cos(var5));
            var4 = MathHelper.clamp_int(var4, 0, 15);
            if (this.inverted) {
                var4 = 15 - var4;
            }

            if (var3.getValue(POWER) != var4) {
                par0.setBlockState(par1, var3.withProperty(POWER, var4), 3);
            }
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
        if (par3.isAllowEdit()) {
            if (par0.isRemote) {
                return true;
            }

            if (this.inverted) {
                par0.setBlockState(
                    par1, Blocks.daylight_detector.getDefaultState().withProperty(POWER, par2.getValue(POWER)), 4
                );
                Blocks.daylight_detector.updatePower(par0, par1);
            } else {
                par0.setBlockState(
                    par1,
                    Blocks.daylight_detector_inverted.getDefaultState().withProperty(POWER, par2.getValue(POWER)),
                    4
                );
                Blocks.daylight_detector_inverted.updatePower(par0, par1);
            }

            return true;
        } else {
            return super.onBlockActivated(par0, par1, par2, par3, par4, par5, par6, par7);
        }
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Item.getItemFromBlock(Blocks.daylight_detector);
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Item.getItemFromBlock(Blocks.daylight_detector);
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
    public int getRenderType() {
        return 3;
    }

    @Override
    public boolean canProvidePower() {
        return true;
    }

    @Override
    public TileEntity createNewTileEntity(World par0, int par1) {
        return new TileEntityDaylightDetector();
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(POWER, par0);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(POWER);
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, POWER);
    }

    @Override
    public void getSubBlocks(Item par0, CreativeTabs par1, List<ItemStack> par2) {
        if (!this.inverted) {
            super.getSubBlocks(par0, par1, par2);
        }
    }
}
