package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.util.MathHelper;

public class EntityAIArrowAttack extends EntityAIBase {
    private final EntityLiving entityHost;
    private final IRangedAttackMob rangedAttackEntityHost;
    private EntityLivingBase attackTarget;
    private int rangedAttackTime = -1;
    private double entityMoveSpeed;
    private int field_75318_f;
    private int field_96561_g;
    private int maxRangedAttackTime;
    private float field_96562_i;
    private float maxAttackDistance;

    public EntityAIArrowAttack(IRangedAttackMob par0, double par1, int par2, float par3) {
        this(par0, par1, (int)par3, (int)par3, par3);
    }

    public EntityAIArrowAttack(IRangedAttackMob par0, double par1, int par2, int par3, float par4) {
        if (!(par0 instanceof EntityLivingBase)) {
            throw new IllegalArgumentException("ArrowAttackGoal requires Mob implements RangedAttackMob");
        }

        this.rangedAttackEntityHost = par0;
        this.entityHost = (EntityLiving)par0;
        this.entityMoveSpeed = par1;
        this.field_96561_g = par3;
        this.maxRangedAttackTime = (int)par4;
        this.field_96562_i = par4;
        this.maxAttackDistance = par4 * par4;
        this.setMutexBits(3);
    }

    @Override
    public boolean shouldExecute() {
        EntityLivingBase var1 = this.entityHost.getAttackTarget();
        if (var1 == null) {
            return false;
        }

        this.attackTarget = var1;
        return true;
    }

    @Override
    public boolean continueExecuting() {
        return this.shouldExecute() || !this.entityHost.getNavigator().noPath();
    }

    @Override
    public void resetTask() {
        this.attackTarget = null;
        this.field_75318_f = 0;
        this.rangedAttackTime = -1;
    }

    @Override
    public void updateTask() {
        double var1 = this.entityHost
            .getDistanceSq(
                this.attackTarget.posX, this.attackTarget.getEntityBoundingBox().minY, this.attackTarget.posZ
            );
        boolean var3 = this.entityHost.getEntitySenses().canSee(this.attackTarget);
        if (var3) {
            this.field_75318_f++;
        } else {
            this.field_75318_f = 0;
        }

        if (var1 <= this.maxAttackDistance && this.field_75318_f >= 20) {
            this.entityHost.getNavigator().clearPathEntity();
        } else {
            this.entityHost.getNavigator().tryMoveToEntityLiving(this.attackTarget, this.entityMoveSpeed);
        }

        this.entityHost.getLookHelper().setLookPositionWithEntity(this.attackTarget, 30.0F, 30.0F);
        if (--this.rangedAttackTime == 0) {
            if (var1 > this.maxAttackDistance || !var3) {
                return;
            }

            float var4 = MathHelper.sqrt_double(var1) / this.field_96562_i;
            float var5 = MathHelper.clamp_float(var4, 0.1F, 1.0F);
            this.rangedAttackEntityHost.attackEntityWithRangedAttack(this.attackTarget, var5);
            this.rangedAttackTime = MathHelper.floor_float(
                var4 * (this.maxRangedAttackTime - this.field_96561_g) + this.field_96561_g
            );
        } else if (this.rangedAttackTime < 0) {
            float var6 = MathHelper.sqrt_double(var1) / this.field_96562_i;
            this.rangedAttackTime = MathHelper.floor_float(
                var6 * (this.maxRangedAttackTime - this.field_96561_g) + this.field_96561_g
            );
        }
    }
}
