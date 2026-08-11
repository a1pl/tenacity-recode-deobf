package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class PathNavigateClimber extends PathNavigateGround {
    private BlockPos targetPosition;

    public PathNavigateClimber(EntityLiving par0, World par1) {
        super(par0, par1);
    }

    @Override
    public PathEntity getPathToPos(BlockPos par0) {
        this.targetPosition = par0;
        return super.getPathToPos(par0);
    }

    @Override
    public PathEntity getPathToEntityLiving(Entity par0) {
        this.targetPosition = new BlockPos(par0);
        return super.getPathToEntityLiving(par0);
    }

    @Override
    public boolean tryMoveToEntityLiving(Entity par0, double par1) {
        PathEntity var4 = this.getPathToEntityLiving(par0);
        if (var4 != null) {
            return this.setPath(var4, par1);
        }

        this.targetPosition = new BlockPos(par0);
        this.speed = par1;
        return true;
    }

    @Override
    public void onUpdateNavigation() {
        if (!this.noPath()) {
            super.onUpdateNavigation();
        } else if (this.targetPosition != null) {
            double var1 = this.theEntity.width * this.theEntity.width;
            if (!(this.theEntity.getDistanceSqToCenter(this.targetPosition) >= var1)
                || !(this.theEntity.posY <= this.targetPosition.getY())
                    && !(
                        this.theEntity
                                .getDistanceSqToCenter(
                                    new BlockPos(
                                        this.targetPosition.getX(),
                                        MathHelper.floor_double(this.theEntity.posY),
                                        this.targetPosition.getZ()
                                    )
                                )
                            >= var1
                    )) {
                this.targetPosition = null;
            } else {
                this.theEntity
                    .getMoveHelper()
                    .setMoveTo(
                        this.targetPosition.getX(), this.targetPosition.getY(), this.targetPosition.getZ(), this.speed
                    );
            }
        }
    }
}
