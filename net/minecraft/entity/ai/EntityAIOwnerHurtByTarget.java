package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAIOwnerHurtByTarget extends EntityAITarget {
    EntityTameable theDefendingTameable;
    EntityLivingBase theOwnerAttacker;
    private int field_142051_e;

    public EntityAIOwnerHurtByTarget(EntityTameable par0) {
        super(par0, false);
        this.theDefendingTameable = par0;
        this.setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        if (!this.theDefendingTameable.isTamed()) {
            return false;
        }

        EntityLivingBase var1 = this.theDefendingTameable.getOwner();
        if (var1 == null) {
            return false;
        }

        this.theOwnerAttacker = var1.getAITarget();
        int var2 = var1.getRevengeTimer();
        return var2 != this.field_142051_e
            && this.isSuitableTarget(this.theOwnerAttacker, false)
            && this.theDefendingTameable.shouldAttackEntity(this.theOwnerAttacker, var1);
    }

    @Override
    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.theOwnerAttacker);
        EntityLivingBase var1 = this.theDefendingTameable.getOwner();
        if (var1 != null) {
            this.field_142051_e = var1.getRevengeTimer();
        }

        super.startExecuting();
    }
}
