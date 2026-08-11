package net.minecraft.block;

import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockPressurePlate extends BlockBasePressurePlate {
    public static final PropertyBool POWERED = PropertyBool.create("powered");
    private final BlockPressurePlate.Sensitivity sensitivity;

    protected BlockPressurePlate(Material par0, BlockPressurePlate.Sensitivity par1) {
        super(par0);
        this.setDefaultState(this.blockState.getBaseState().withProperty(POWERED, false));
        this.sensitivity = par1;
    }

    @Override
    protected int getRedstoneStrength(IBlockState par0) {
        return par0.getValue(POWERED) ? 15 : 0;
    }

    @Override
    protected IBlockState setRedstoneStrength(IBlockState par0, int par1) {
        return par0.withProperty(POWERED, par1 > 0);
    }

    @Override
    protected int computeRedstoneStrength(World par0, BlockPos par1) {
        AxisAlignedBB var3 = this.getSensitiveAABB(par1);
        List var4;
        switch (this.sensitivity) {
            case EVERYTHING:
                var4 = par0.getEntitiesWithinAABBExcludingEntity((Entity)null, var3);
                break;
            case MOBS:
                var4 = par0.getEntitiesWithinAABB(EntityLivingBase.class, var3);
                break;
            default:
                return 0;
        }

        if (!var4.isEmpty()) {
            for (Entity var6 : var4) {
                if (!var6.doesEntityNotTriggerPressurePlate()) {
                    return 15;
                }
            }
        }

        return 0;
    }

    @Override
    public IBlockState getStateFromMeta(int par0) {
        return this.getDefaultState().withProperty(POWERED, par0 == 1);
    }

    @Override
    public int getMetaFromState(IBlockState par0) {
        return par0.getValue(POWERED) ? 1 : 0;
    }

    @Override
    protected BlockState createBlockState() {
        return new BlockState(this, POWERED);
    }

    public enum Sensitivity {
        EVERYTHING,
        MOBS;
    }
}
