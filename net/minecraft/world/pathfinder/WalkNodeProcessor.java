package net.minecraft.world.pathfinder;

import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;

public class WalkNodeProcessor extends NodeProcessor {
    private boolean canEnterDoors;
    private boolean canBreakDoors;
    private boolean avoidsWater;
    private boolean canSwim;
    private boolean shouldAvoidWater;

    @Override
    public void initProcessor(IBlockAccess par0, Entity par1) {
        super.initProcessor(par0, par1);
        this.shouldAvoidWater = this.avoidsWater;
    }

    @Override
    public void postProcess() {
        super.postProcess();
        this.avoidsWater = this.shouldAvoidWater;
    }

    @Override
    public PathPoint getPathPointTo(Entity par0) {
        int var2;
        if (this.canSwim && par0.isInWater()) {
            var2 = (int)par0.getEntityBoundingBox().minY;
            BlockPos.MutableBlockPos var3 = new BlockPos.MutableBlockPos(
                MathHelper.floor_double(par0.posX), var2, MathHelper.floor_double(par0.posZ)
            );

            for (Block var4 = this.blockaccess.getBlockState(var3).getBlock();
                var4 == Blocks.flowing_water || var4 == Blocks.water;
                var4 = this.blockaccess.getBlockState(var3).getBlock()
            ) {
                var3.set(MathHelper.floor_double(par0.posX), ++var2, MathHelper.floor_double(par0.posZ));
            }

            this.avoidsWater = false;
        } else {
            var2 = MathHelper.floor_double(par0.getEntityBoundingBox().minY + 0.5);
        }

        return this.openPoint(
            MathHelper.floor_double(par0.getEntityBoundingBox().minX),
            var2,
            MathHelper.floor_double(par0.getEntityBoundingBox().minZ)
        );
    }

    @Override
    public PathPoint getPathPointToCoords(Entity par0, double par1, double par2, double par3) {
        return this.openPoint(
            MathHelper.floor_double(par1 - par0.width / 2.0F),
            MathHelper.floor_double(par3),
            MathHelper.floor_double(par3 - par0.width / 2.0F)
        );
    }

    @Override
    public int findPathOptions(PathPoint[] par0, Entity par1, PathPoint par2, PathPoint par3, float par4) {
        int var6 = 0;
        byte var7 = 0;
        if (this.getVerticalOffset(par1, par2.xCoord, par2.yCoord + 1, par2.zCoord) == 1) {
            var7 = 1;
        }

        PathPoint var8 = this.getSafePoint(par1, par2.xCoord, par2.yCoord, par2.zCoord + 1, var7);
        PathPoint var9 = this.getSafePoint(par1, par2.xCoord - 1, par2.yCoord, par2.zCoord, var7);
        PathPoint var10 = this.getSafePoint(par1, par2.xCoord + 1, par2.yCoord, par2.zCoord, var7);
        PathPoint var11 = this.getSafePoint(par1, par2.xCoord, par2.yCoord, par2.zCoord - 1, var7);
        if (var8 != null && !var8.visited && var8.distanceTo(par3) < par4) {
            par0[var6++] = var8;
        }

        if (var9 != null && !var9.visited && var9.distanceTo(par3) < par4) {
            par0[var6++] = var9;
        }

        if (var10 != null && !var10.visited && var10.distanceTo(par3) < par4) {
            par0[var6++] = var10;
        }

        if (var11 != null && !var11.visited && var11.distanceTo(par3) < par4) {
            par0[var6++] = var11;
        }

        return var6;
    }

    private PathPoint getSafePoint(Entity par0, int par1, int par2, int par3, int par4) {
        PathPoint var6 = null;
        int var7 = this.getVerticalOffset(par0, par1, par2, par3);
        if (var7 == 2) {
            return this.openPoint(par1, par2, par3);
        }

        if (var7 == 1) {
            var6 = this.openPoint(par1, par2, par3);
        }

        if (var6 == null
            && par4 > 0
            && var7 != -3
            && var7 != -4
            && this.getVerticalOffset(par0, par1, par2 + par4, par3) == 1) {
            var6 = this.openPoint(par1, par2 + par4, par3);
            par2 += par4;
        }

        if (var6 != null) {
            int var8 = 0;
            int var9 = 0;

            while (par2 > 0) {
                var9 = this.getVerticalOffset(par0, par1, par2 - 1, par3);
                if (this.avoidsWater && var9 == -1) {
                    return null;
                }

                if (var9 != 1) {
                    break;
                }

                if (var8++ >= par0.getMaxFallHeight()) {
                    return null;
                }

                if (--par2 <= 0) {
                    return null;
                }

                var6 = this.openPoint(par1, par2, par3);
            }

            if (var9 == -2) {
                return null;
            }
        }

        return var6;
    }

    private int getVerticalOffset(Entity par0, int par1, int par2, int par3) {
        return func_176170_a(
            this.blockaccess,
            par0,
            par1,
            par2,
            par3,
            this.entitySizeX,
            this.entitySizeY,
            this.entitySizeZ,
            this.avoidsWater,
            this.canBreakDoors,
            this.canEnterDoors
        );
    }

    public static int func_176170_a(
        IBlockAccess par0,
        Entity par1,
        int par2,
        int par3,
        int par4,
        int par5,
        int par6,
        int par7,
        boolean par8,
        boolean par9,
        boolean par10
    ) {
        boolean var11 = false;
        BlockPos var12 = new BlockPos(par1);
        BlockPos.MutableBlockPos var13 = new BlockPos.MutableBlockPos();

        for (int var14 = par2; var14 < par2 + par5; var14++) {
            for (int var15 = par3; var15 < par3 + par6; var15++) {
                for (int var16 = par4; var16 < par4 + par7; var16++) {
                    var13.set(var14, var15, var16);
                    Block var17 = par0.getBlockState(var13).getBlock();
                    if (var17.getMaterial() != Material.air) {
                        if (var17 == Blocks.trapdoor || var17 == Blocks.iron_trapdoor) {
                            var11 = true;
                        } else if (var17 != Blocks.flowing_water && var17 != Blocks.water) {
                            if (!par10 && var17 instanceof BlockDoor && var17.getMaterial() == Material.wood) {
                                return 0;
                            }
                        } else {
                            if (par8) {
                                return -1;
                            }

                            var11 = true;
                        }

                        if (par1.worldObj.getBlockState(var13).getBlock() instanceof BlockRailBase) {
                            if (!(par1.worldObj.getBlockState(var12).getBlock() instanceof BlockRailBase)
                                && !(par1.worldObj.getBlockState(var12.down()).getBlock() instanceof BlockRailBase)) {
                                return -3;
                            }
                        } else if (!var17.isPassable(par0, var13)
                            && (!par9 || !(var17 instanceof BlockDoor) || var17.getMaterial() != Material.wood)) {
                            if (var17 instanceof BlockFence
                                || var17 instanceof BlockFenceGate
                                || var17 instanceof BlockWall) {
                                return -3;
                            }

                            if (var17 == Blocks.trapdoor || var17 == Blocks.iron_trapdoor) {
                                return -4;
                            }

                            Material var18 = var17.getMaterial();
                            if (var18 != Material.lava) {
                                return 0;
                            }

                            if (!par1.isInLava()) {
                                return -2;
                            }
                        }
                    }
                }
            }
        }

        return var11 ? 2 : 1;
    }

    public void setEnterDoors(boolean par0) {
        this.canEnterDoors = par0;
    }

    public void setBreakDoors(boolean par0) {
        this.canBreakDoors = par0;
    }

    public void setAvoidsWater(boolean par0) {
        this.avoidsWater = par0;
    }

    public void setCanSwim(boolean par0) {
        this.canSwim = par0;
    }

    public boolean getEnterDoors() {
        return this.canEnterDoors;
    }

    public boolean getCanSwim() {
        return this.canSwim;
    }

    public boolean getAvoidsWater() {
        return this.avoidsWater;
    }
}
