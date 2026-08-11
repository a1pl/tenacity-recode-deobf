package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAIOwnerHurtTarget extends EntityAITarget {
    EntityTameable theEntityTameable;
    EntityLivingBase theTarget;
    private int field_142050_e;

    public EntityAIOwnerHurtTarget(EntityTameable par0) {
        super(par0, false);
        this.theEntityTameable = par0;
        this.setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        if (!this.theEntityTameable.isTamed()) {
            return false;
        }

        EntityLivingBase var1 = this.theEntityTameable.getOwner();
        if (var1 == null) {
            return false;
        }

        this.theTarget = var1.getLastAttacker();
        int var2 = var1.getLastAttackerTime();
        return var2 != this.field_142050_e
            && this.isSuitableTarget(this.theTarget, false)
            && this.theEntityTameable.shouldAttackEntity(this.theTarget, var1);
    }

    @Override
    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.theTarget);
        EntityLivingBase var1 = this.theEntityTameable.getOwner();
        if (var1 != null) {
            this.field_142050_e = var1.getLastAttackerTime();
        }

        super.startExecuting();
    }
}
