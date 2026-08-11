package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockRedstoneRepeater extends BlockRedstoneDiode {
    public static final PropertyBool LOCKED = PropertyBool.create("locked");
    public static final PropertyInteger DELAY = PropertyInteger.create("delay", 1, 4);

    protected BlockRedstoneRepeater(boolean par0) {
        super(par0);
        this.setDefaultState(
            this.blockState
                .getBaseState()
                .withProperty(FACING, EnumFacing.NORTH)
                .withProperty(DELAY, 1)
                .withProperty(LOCKED, false)
        );
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.diode.name");
    }

    @Override
    public IBlockState getActualState(IBlockState par0, IBlockAccess par1, BlockPos par2) {
        return par0.withProperty(LOCKED, this.isLocked(par1, par2, par0));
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
        if (!par3.capabilities.allowEdit) {
            return false;
        }

        par0.setBlockState(par1, par2.cycleProperty(DELAY), 3);
        return true;
    }

    @Override
    protected int getDelay(IBlockState par0) {
        return par0.getValue(DELAY) * 2;
    }

    @Override
    protected IBlockState getPoweredState(IBlockState par0) {
        Integer var2 = par0.getValue(DELAY);
        Boolean var3 = par0.getValue(LOCKED);
        EnumFacing var4 = par0.getValue(FACING);
        return Blocks.powered_repeater
            .getDefaultState()
            .withProperty(FACING, var4)
            .withProperty(DELAY, var2)
            .withProperty(LOCKED, var3);
    }

    @Override
    protected IBlockState getUnpoweredState(IBlockState par0) {
        Integer var2 = par0.getValue(DELAY);
        Boolean var3 = par0.getValue(LOCKED);
        EnumFacing var4 = par0.getValue(FACING);
        return Blocks.unpowered_repeater
            .getDefaultState()
            .withProperty(FACING, var4)
            .withProperty(DELAY, var2)
            .withProperty(LOCKED, var3);
    }

    @Override
    public Item getItemDropped(IBlockState par0, Random par1, int par2) {
        return Items.repeater;
    }

    @Override
    public Item getItem(World par0, BlockPos par1) {
        return Items.repeater;
    }

    @Override
    public boolean isLocked(IBlockAccess par0, BlockPos par1, IBlockState par2) {
        return this.getPowerOnSides(par0, par1, par2) > 0;
    }

    @Override
    protected boolean canPowerSide(Block par0) {
        return isRedstoneRepeaterBlockID(par0);
    }

    @Override
    public void randomDisplayTick(World par0, BlockPos par1, IBlockState par2, Random par3) {
        if (this.isRepeaterPowered) {
            EnumFacing var5 = par2.getValue(FACING);
            double var6 = par1.getX() + 0.5F + (par3.nextFloat() - 0.5F) * 0.2;
            double var8 = par1.getY() + 0.4F + (par3.nextFloat() - 0.5F) * 0.2;
            double var10 = par1.getZ() + 0.5F + (par3.nextFloat() - 0.5F) * 0.2;
            float var12 = -5.0F;
            if (par3.nextBoolean()) {
                var12 = par2.getValue(DELAY) * 2 - 1;
            }

            var12 /= 16.0F;
            double var13 = var12 * var5.getFrontOffsetX();
            double var15 = var12 * var5.getFrontOffsetZ();
            par0.spawnParticle(EnumParticleTypes.REDSTONE, var6 + var13, var8, var10 + var15, 0.0, 0.0, 0.0);
        }
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        super.breakBlock(par0, par1, par2);
        this.notifyNeighbors(par0, par1, par2);
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState()
            .withProperty(FACING, EnumFacing.getHorizontal(par0))
            .withProperty(LOCKED, false)
            .withProperty(DELAY, 1 + (par0 >> 2));
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        int var2 = 0;
        var2 |= par0.getValue(FACING).getHorizontalIndex();
        return var2 | par0.getValue(DELAY) - 1 << 2;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, FACING, DELAY, LOCKED);
    }
}
