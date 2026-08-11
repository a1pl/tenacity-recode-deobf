package net.minecraft.block;

import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockAir extends Block {
    private static Map mapOriginalOpacity = new IdentityHashMap();

    protected BlockAir() {
        super(Material.air);
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World par0, BlockPos par1, IBlockState par2) {
        return null;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean canCollideCheck(IBlockState par0, boolean par1) {
        return false;
    }

    @Override
    public void dropBlockAsItemWithChance(World par0, BlockPos par1, IBlockState par2, float par3, int par4) {
    }

    @Override
    public boolean isReplaceable(World par0, BlockPos par1) {
        return true;
    }

    public static void setLightOpacity(Block par0, int par1) {
        if (!mapOriginalOpacity.containsKey(par0)) {
            mapOriginalOpacity.put(par0, par0.lightOpacity);
        }

        par0.lightOpacity = par1;
    }

    public static void restoreLightOpacity(Block par0) {
        if (mapOriginalOpacity.containsKey(par0)) {
            int var1 = (Integer)mapOriginalOpacity.get(par0);
            setLightOpacity(par0, var1);
        }
    }
}
