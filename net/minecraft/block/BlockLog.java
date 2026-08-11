package net.minecraft.block;

import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.world.World;

public abstract class BlockLog extends BlockRotatedPillar {
    public static final PropertyEnum<BlockLog.EnumAxis> LOG_AXIS = PropertyEnum.create("axis", BlockLog.EnumAxis.class);

    public BlockLog() {
        super(Material.wood);
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.setHardness(2.0F);
        this.setStepSound(soundTypeWood);
    }

    @Override
    public void breakBlock(World par0, BlockPos par1, IBlockState par2) {
        byte var4 = 4;
        int var5 = var4 + 1;
        if (par0.isAreaLoaded(par1.add(-var5, -var5, -var5), par1.add(var5, var5, var5))) {
            for (BlockPos var7 : BlockPos.getAllInBox(par1.add(-var4, -var4, -var4), par1.add(var4, var4, var4))) {
                IBlockState var8 = par0.getBlockState(var7);
                if (var8.getBlock().getMaterial() == Material.leaves && !var8.getValue(BlockLeaves.CHECK_DECAY)) {
                    par0.setBlockState(var7, var8.withProperty(BlockLeaves.CHECK_DECAY, true), 4);
                }
            }
        }
    }

    @Override
    public IBlockState onBlockPlaced(
        World par0, BlockPos par1, EnumFacing par2, float par3, float par4, float par5, int par6, EntityLivingBase par7
    ) {
        return super.onBlockPlaced(par0, par1, par2, par3, par4, par5, par6, par7)
            .withProperty(LOG_AXIS, BlockLog.EnumAxis.fromFacingAxis(par2.getAxis()));
    }

    public enum EnumAxis implements IStringSerializable {
        X("x"),
        Y("y"),
        Z("z"),
        NONE("none");

        private final String name;

        EnumAxis(String par2) {
            this.name = par2;
        }

        @Override
        public String toString() {
            return this.name;
        }

        public static BlockLog.EnumAxis fromFacingAxis(EnumFacing.Axis par0) {
            switch (par0) {
                case X:
                    return X;
                case Y:
                    return Y;
                case Z:
                    return Z;
                default:
                    return NONE;
            }
        }

        @Override
        public String getName() {
            return this.name;
        }
    }
}
