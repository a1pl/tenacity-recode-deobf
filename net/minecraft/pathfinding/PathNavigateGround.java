package net.minecraft.pathfinding;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.pathfinder.WalkNodeProcessor;

public class PathNavigateGround extends PathNavigate {
    protected WalkNodeProcessor nodeProcessor;
    private boolean shouldAvoidSun;

    public PathNavigateGround(EntityLiving par0, World par1) {
        super(par0, par1);
    }

    @Override
    protected PathFinder getPathFinder() {
        this.nodeProcessor = new WalkNodeProcessor();
        this.nodeProcessor.setEnterDoors(true);
        return new PathFinder(this.nodeProcessor);
    }

    @Override
    protected boolean canNavigate() {
        return this.theEntity.onGround
            || this.getCanSwim() && this.isInLiquid()
            || this.theEntity.isRiding()
                && this.theEntity instanceof EntityZombie
                && this.theEntity.ridingEntity instanceof EntityChicken;
    }

    @Override
    protected Vec3 getEntityPosition() {
        return new Vec3(this.theEntity.posX, this.getPathablePosY(), this.theEntity.posZ);
    }

    private int getPathablePosY() {
        if (this.theEntity.isInWater() && this.getCanSwim()) {
            int var1 = (int)this.theEntity.getEntityBoundingBox().minY;
            Block var2 = this.worldObj
                .getBlockState(
                    new BlockPos(
                        MathHelper.floor_double(this.theEntity.posX),
                        var1,
                        MathHelper.floor_double(this.theEntity.posZ)
                    )
                )
                .getBlock();
            int var3 = 0;

            while (var2 == Blocks.flowing_water || var2 == Blocks.water) {
                var2 = this.worldObj
                    .getBlockState(
                        new BlockPos(
                            MathHelper.floor_double(this.theEntity.posX),
                            ++var1,
                            MathHelper.floor_double(this.theEntity.posZ)
                        )
                    )
                    .getBlock();
                if (++var3 > 16) {
                    return (int)this.theEntity.getEntityBoundingBox().minY;
                }
            }

            return var1;
        } else {
            return (int)(this.theEntity.getEntityBoundingBox().minY + 0.5);
        }
    }

    @Override
    protected void removeSunnyPath() {
        super.removeSunnyPath();
        if (this.shouldAvoidSun) {
            if (this.worldObj
                .canSeeSky(
                    new BlockPos(
                        MathHelper.floor_double(this.theEntity.posX),
                        (int)(this.theEntity.getEntityBoundingBox().minY + 0.5),
                        MathHelper.floor_double(this.theEntity.posZ)
                    )
                )) {
                return;
            }

            for (int var1 = 0; var1 < this.currentPath.getCurrentPathLength(); var1++) {
                PathPoint var2 = this.currentPath.getPathPointFromIndex(var1);
                if (this.worldObj.canSeeSky(new BlockPos(var2.xCoord, var2.yCoord, var2.zCoord))) {
                    this.currentPath.setCurrentPathLength(var1 - 1);
                    return;
                }
            }
        }
    }

    @Override
    protected boolean isDirectPathBetweenPoints(Vec3 par0, Vec3 par1, int par2, int par3, int par4) {
        int var6 = MathHelper.floor_double(par0.xCoord);
        int var7 = MathHelper.floor_double(par0.zCoord);
        double var8 = par1.xCoord - par0.xCoord;
        double var10 = par1.zCoord - par0.zCoord;
        double var12 = var8 * var8 + var10 * var10;
        if (var12 < 1.0E-8) {
            return false;
        }

        double var14 = 1.0 / Math.sqrt(var12);
        var8 *= var14;
        var10 *= var14;
        par2 += 2;
        par4 += 2;
        if (!this.isSafeToStandAt(var6, (int)par0.yCoord, var7, par2, par3, par4, par0, var8, var10)) {
            return false;
        }

        par2 -= 2;
        par4 -= 2;
        double var16 = 1.0 / Math.abs(var8);
        double var18 = 1.0 / Math.abs(var10);
        double var20 = var6 * 1 - par0.xCoord;
        double var22 = var7 * 1 - par0.zCoord;
        if (var8 >= 0.0) {
            var20++;
        }

        if (var10 >= 0.0) {
            var22++;
        }

        var20 /= var8;
        var22 /= var10;
        int var24 = var8 < 0.0 ? -1 : 1;
        int var25 = var10 < 0.0 ? -1 : 1;
        int var26 = MathHelper.floor_double(par1.xCoord);
        int var27 = MathHelper.floor_double(par1.zCoord);
        int var28 = var26 - var6;
        int var29 = var27 - var7;

        while (var28 * var24 > 0 || var29 * var25 > 0) {
            if (var20 < var22) {
                var20 += var16;
                var6 += var24;
                var28 = var26 - var6;
            } else {
                var22 += var18;
                var7 += var25;
                var29 = var27 - var7;
            }

            if (!this.isSafeToStandAt(var6, (int)par0.yCoord, var7, par2, par3, par4, par0, var8, var10)) {
                return false;
            }
        }

        return true;
    }

    private boolean isSafeToStandAt(
        int par0, int par1, int par2, int par3, int par4, int par5, Vec3 par6, double par7, double par8
    ) {
        int var12 = par0 - par3 / 2;
        int var13 = par2 - par5 / 2;
        if (!this.isPositionClear(var12, par1, var13, par3, par4, par5, par6, par7, par8)) {
            return false;
        }

        for (int var14 = var12; var14 < var12 + par3; var14++) {
            for (int var15 = var13; var15 < var13 + par5; var15++) {
                double var16 = var14 + 0.5 - par6.xCoord;
                double var18 = var15 + 0.5 - par6.zCoord;
                if (var16 * par7 + var18 * par8 >= 0.0) {
                    Block var20 = this.worldObj.getBlockState(new BlockPos(var14, par1 - 1, var15)).getBlock();
                    Material var21 = var20.getMaterial();
                    if (var21 == Material.air) {
                        return false;
                    }

                    if (var21 == Material.water && !this.theEntity.isInWater()) {
                        return false;
                    }

                    if (var21 == Material.lava) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private boolean isPositionClear(
        int par0, int par1, int par2, int par3, int par4, int par5, Vec3 par6, double par7, double par8
    ) {
        for (BlockPos var13 : BlockPos.getAllInBox(
            new BlockPos(par0, par1, par2), new BlockPos(par0 + par3 - 1, par1 + par4 - 1, par2 + par5 - 1)
        )) {
            double var14 = var13.getX() + 0.5 - par6.xCoord;
            double var16 = var13.getZ() + 0.5 - par6.zCoord;
            if (var14 * par7 + var16 * par8 >= 0.0) {
                Block var18 = this.worldObj.getBlockState(var13).getBlock();
                if (!var18.isPassable(this.worldObj, var13)) {
                    return false;
                }
            }
        }

        return true;
    }

    public void setAvoidsWater(boolean par0) {
        this.nodeProcessor.setAvoidsWater(par0);
    }

    public boolean getAvoidsWater() {
        return this.nodeProcessor.getAvoidsWater();
    }

    public void setBreakDoors(boolean par0) {
        this.nodeProcessor.setBreakDoors(par0);
    }

    public void setEnterDoors(boolean par0) {
        this.nodeProcessor.setEnterDoors(par0);
    }

    public boolean getEnterDoors() {
        return this.nodeProcessor.getEnterDoors();
    }

    public void setCanSwim(boolean par0) {
        this.nodeProcessor.setCanSwim(par0);
    }

    public boolean getCanSwim() {
        return this.nodeProcessor.getCanSwim();
    }

    public void setAvoidSun(boolean par0) {
        this.shouldAvoidSun = par0;
    }
}
