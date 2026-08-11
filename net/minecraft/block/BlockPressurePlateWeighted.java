package net.minecraft.block;

import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockPressurePlateWeighted extends BlockBasePressurePlate {
    public static final PropertyInteger POWER = PropertyInteger.create("power", 0, 15);
    private final int field_150068_a;

    protected BlockPressurePlateWeighted(Material par0, int par1) {
        this(par0, par1, par0.getMaterialMapColor());
    }

    protected BlockPressurePlateWeighted(Material par0, int par1, MapColor par2) {
        super(par0, par2);
        this.setDefaultState(this.blockState.getBaseState().withProperty(POWER, 0));
        this.field_150068_a = par1;
    }

    @Override
    protected int computeRedstoneStrength(World par0, BlockPos par1) {
        int var3 = Math.min(
            par0.getEntitiesWithinAABB(Entity.class, this.getSensitiveAABB(par1)).size(), this.field_150068_a
        );
        if (var3 > 0) {
            float var4 = (float)Math.min(this.field_150068_a, var3) / this.field_150068_a;
            return MathHelper.ceiling_float_int(var4 * 15.0F);
        } else {
            return 0;
        }
    }

    @Override
    protected int getRedstoneStrength(IBlockState par0) {
        return par0.getValue(POWER);
    }

    @Override
    protected IBlockState setRedstoneStrength(IBlockState par0, int par1) {
        return par0.withProperty(POWER, par1);
    }

    @Override
    public int tickRate(World par0) {
        return 10;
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
}
