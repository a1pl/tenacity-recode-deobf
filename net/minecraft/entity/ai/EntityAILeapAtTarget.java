package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class EntityAILeapAtTarget extends EntityAIBase {
    EntityLiving leaper;
    EntityLivingBase leapTarget;
    float leapMotionY;

    public EntityAILeapAtTarget(EntityLiving par0, float par1) {
        this.leaper = par0;
        this.leapMotionY = par1;
        this.setMutexBits(5);
    }

    @Override
    public boolean shouldExecute() {
        this.leapTarget = this.leaper.getAttackTarget();
        if (this.leapTarget == null) {
            return false;
        }

        double var1 = this.leaper.getDistanceSqToEntity(this.leapTarget);
        return !(var1 >= 4.0) || !(var1 <= 16.0)
            ? false
            : (!this.leaper.onGround ? false : this.leaper.getRNG().nextInt(5) == 0);
    }

    @Override
    public boolean continueExecuting() {
        return !this.leaper.onGround;
    }

    @Override
    public void startExecuting() {
        double var1 = this.leapTarget.posX - this.leaper.posX;
        double var3 = this.leapTarget.posZ - this.leaper.posZ;
        float var5 = MathHelper.sqrt_double(var1 * var1 + var3 * var3);
        this.leaper.motionX = this.leaper.motionX + (var1 / var5 * 0.5 * 0.8F + this.leaper.motionX * 0.2F);
        this.leaper.motionZ = this.leaper.motionZ + (var3 / var5 * 0.5 * 0.8F + this.leaper.motionZ * 0.2F);
        this.leaper.motionY = this.leapMotionY;
    }
}
