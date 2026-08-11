package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityAIAttackOnCollide extends EntityAIBase {
    World worldObj;
    protected EntityCreature attacker;
    int attackTick;
    double speedTowardsTarget;
    boolean longMemory;
    PathEntity entityPathEntity;
    Class<? extends Entity> classTarget;
    private int delayCounter;
    private double targetX;
    private double targetY;
    private double targetZ;

    public EntityAIAttackOnCollide(EntityCreature par0, Class<? extends Entity> par1, double par2, boolean par3) {
        this(par0, par2, par3);
        this.classTarget = par1;
    }

    public EntityAIAttackOnCollide(EntityCreature par0, double par1, boolean par2) {
        this.attacker = par0;
        this.worldObj = par0.worldObj;
        this.speedTowardsTarget = par1;
        this.longMemory = par2;
        this.setMutexBits(3);
    }

    @Override
    public boolean shouldExecute() {
        EntityLivingBase var1 = this.attacker.getAttackTarget();
        if (var1 == null) {
            return false;
        }

        if (!var1.isEntityAlive()) {
            return false;
        }

        if (this.classTarget != null && !this.classTarget.isAssignableFrom(var1.getClass())) {
            return false;
        }

        this.entityPathEntity = this.attacker.getNavigator().getPathToEntityLiving(var1);
        return this.entityPathEntity != null;
    }

    @Override
    public boolean continueExecuting() {
        EntityLivingBase var1 = this.attacker.getAttackTarget();
        return var1 == null
            ? false
            : (
                !var1.isEntityAlive()
                    ? false
                    : (
                        !this.longMemory
                            ? !this.attacker.getNavigator().noPath()
                            : this.attacker.isWithinHomeDistanceFromPosition(new BlockPos(var1))
                    )
            );
    }

    @Override
    public void startExecuting() {
        this.attacker.getNavigator().setPath(this.entityPathEntity, this.speedTowardsTarget);
        this.delayCounter = 0;
    }

    @Override
    public void resetTask() {
        this.attacker.getNavigator().clearPathEntity();
    }

    @Override
    public void updateTask() {
        EntityLivingBase var1 = this.attacker.getAttackTarget();
        this.attacker.getLookHelper().setLookPositionWithEntity(var1, 30.0F, 30.0F);
        double var2 = this.attacker.getDistanceSq(var1.posX, var1.getEntityBoundingBox().minY, var1.posZ);
        double var4 = this.func_179512_a(var1);
        this.delayCounter--;
        if ((this.longMemory || this.attacker.getEntitySenses().canSee(var1))
            && this.delayCounter <= 0
            && (
                this.targetX == 0.0 && this.targetY == 0.0 && this.targetZ == 0.0
                    || var1.getDistanceSq(this.targetX, this.targetY, this.targetZ) >= 1.0
                    || this.attacker.getRNG().nextFloat() < 0.05F
            )) {
            this.targetX = var1.posX;
            this.targetY = var1.getEntityBoundingBox().minY;
            this.targetZ = var1.posZ;
            this.delayCounter = 4 + this.attacker.getRNG().nextInt(7);
            if (var2 > 1024.0) {
                this.delayCounter += 10;
            } else if (var2 > 256.0) {
                this.delayCounter += 5;
            }

            if (!this.attacker.getNavigator().tryMoveToEntityLiving(var1, this.speedTowardsTarget)) {
                this.delayCounter += 15;
            }
        }

        this.attackTick = Math.max(this.attackTick - 1, 0);
        if (var2 <= var4 && this.attackTick <= 0) {
            this.attackTick = 20;
            if (this.attacker.getHeldItem() != null) {
                this.attacker.swingItem();
            }

            this.attacker.attackEntityAsMob(var1);
        }
    }

    protected double func_179512_a(EntityLivingBase par0) {
        return this.attacker.width * 2.0F * this.attacker.width * 2.0F + par0.width;
    }
}
