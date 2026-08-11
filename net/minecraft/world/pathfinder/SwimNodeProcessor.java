package net.minecraft.world.pathfinder;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;

public class SwimNodeProcessor extends NodeProcessor {
    @Override
    public void initProcessor(IBlockAccess par0, Entity par1) {
        super.initProcessor(par0, par1);
    }

    @Override
    public void postProcess() {
        super.postProcess();
    }

    @Override
    public PathPoint getPathPointTo(Entity par0) {
        return this.openPoint(
            MathHelper.floor_double(par0.getEntityBoundingBox().minX),
            MathHelper.floor_double(par0.getEntityBoundingBox().minY + 0.5),
            MathHelper.floor_double(par0.getEntityBoundingBox().minZ)
        );
    }

    @Override
    public PathPoint getPathPointToCoords(Entity par0, double par1, double par2, double par3) {
        return this.openPoint(
            MathHelper.floor_double(par1 - par0.width / 2.0F),
            MathHelper.floor_double(par3 + 0.5),
            MathHelper.floor_double(par3 - par0.width / 2.0F)
        );
    }

    @Override
    public int findPathOptions(PathPoint[] par0, Entity par1, PathPoint par2, PathPoint par3, float par4) {
        int var6 = 0;

        for (EnumFacing var10 : EnumFacing.values()) {
            PathPoint var11 = this.getSafePoint(
                par1,
                par2.xCoord + var10.getFrontOffsetX(),
                par2.yCoord + var10.getFrontOffsetY(),
                par2.zCoord + var10.getFrontOffsetZ()
            );
            if (var11 != null && !var11.visited && var11.distanceTo(par3) < par4) {
                par0[var6++] = var11;
            }
        }

        return var6;
    }

    private PathPoint getSafePoint(Entity par0, int par1, int par2, int par3) {
        int var5 = this.func_176186_b(par0, par1, par2, par3);
        return var5 == -1 ? this.openPoint(par1, par2, par3) : null;
    }

    private int func_176186_b(Entity par0, int par1, int par2, int par3) {
        BlockPos.MutableBlockPos var5 = new BlockPos.MutableBlockPos();

        for (int var6 = par1; var6 < par1 + this.entitySizeX; var6++) {
            for (int var7 = par2; var7 < par2 + this.entitySizeY; var7++) {
                for (int var8 = par3; var8 < par3 + this.entitySizeZ; var8++) {
                    Block var9 = this.blockaccess.getBlockState(var5.set(var6, var7, var8)).getBlock();
                    if (var9.getMaterial() != Material.water) {
                        return 0;
                    }
                }
            }
        }

        return -1;
    }
}
