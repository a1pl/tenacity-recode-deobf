package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAISit extends EntityAIBase {
    private EntityTameable theEntity;
    private boolean isSitting;

    public EntityAISit(EntityTameable par0) {
        this.theEntity = par0;
        this.setMutexBits(5);
    }

    @Override
    public boolean shouldExecute() {
        if (!this.theEntity.isTamed()) {
            return false;
        }

        if (this.theEntity.isInWater()) {
            return false;
        }

        if (!this.theEntity.onGround) {
            return false;
        }

        EntityLivingBase var1 = this.theEntity.getOwner();
        return var1 == null
            ? true
            : (
                this.theEntity.getDistanceSqToEntity(var1) < 144.0 && var1.getAITarget() != null
                    ? false
                    : this.isSitting
            );
    }

    @Override
    public void startExecuting() {
        this.theEntity.getNavigator().clearPathEntity();
        this.theEntity.setSitting(true);
    }

    @Override
    public void resetTask() {
        this.theEntity.setSitting(false);
    }

    public void setSitting(boolean par0) {
        this.isSitting = par0;
    }
}
