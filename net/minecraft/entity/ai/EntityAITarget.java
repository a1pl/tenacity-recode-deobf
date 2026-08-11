package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.StringUtils;

public abstract class EntityAITarget extends EntityAIBase {
    protected final EntityCreature taskOwner;
    protected boolean shouldCheckSight;
    private boolean nearbyOnly;
    private int targetSearchStatus;
    private int targetSearchDelay;
    private int targetUnseenTicks;

    public EntityAITarget(EntityCreature par0, boolean par1) {
        this(par0, par1, false);
    }

    public EntityAITarget(EntityCreature par0, boolean par1, boolean par2) {
        this.taskOwner = par0;
        this.shouldCheckSight = par1;
        this.nearbyOnly = par2;
    }

    @Override
    public boolean continueExecuting() {
        EntityLivingBase var1 = this.taskOwner.getAttackTarget();
        if (var1 == null) {
            return false;
        }

        if (!var1.isEntityAlive()) {
            return false;
        }

        Team var2 = this.taskOwner.getTeam();
        Team var3 = var1.getTeam();
        if (var2 != null && var3 == var2) {
            return false;
        }

        double var4 = this.getTargetDistance();
        if (this.taskOwner.getDistanceSqToEntity(var1) > var4 * var4) {
            return false;
        }

        if (this.shouldCheckSight) {
            if (this.taskOwner.getEntitySenses().canSee(var1)) {
                this.targetUnseenTicks = 0;
            } else if (++this.targetUnseenTicks > 60) {
                return false;
            }
        }

        return !(var1 instanceof EntityPlayer) || !((EntityPlayer)var1).capabilities.disableDamage;
    }

    protected double getTargetDistance() {
        IAttributeInstance var1 = this.taskOwner.getEntityAttribute(SharedMonsterAttributes.followRange);
        return var1 == null ? 16.0 : var1.getAttributeValue();
    }

    @Override
    public void startExecuting() {
        this.targetSearchStatus = 0;
        this.targetSearchDelay = 0;
        this.targetUnseenTicks = 0;
    }

    @Override
    public void resetTask() {
        this.taskOwner.setAttackTarget((EntityLivingBase)null);
    }

    public static boolean isSuitableTarget(EntityLiving par0, EntityLivingBase par1, boolean par2, boolean par3) {
        if (par1 == null) {
            return false;
        }

        if (par1 == par0) {
            return false;
        }

        if (!par1.isEntityAlive()) {
            return false;
        }

        if (!par0.canAttackClass((Class<? extends EntityLivingBase>)par1.getClass())) {
            return false;
        }

        Team var4 = par0.getTeam();
        Team var5 = par1.getTeam();
        if (var4 != null && var5 == var4) {
            return false;
        }

        if (par0 instanceof IEntityOwnable && StringUtils.isNotEmpty(((IEntityOwnable)par0).getOwnerId())) {
            if (par1 instanceof IEntityOwnable
                && ((IEntityOwnable)par0).getOwnerId().equals(((IEntityOwnable)par1).getOwnerId())) {
                return false;
            }

            if (par1 == ((IEntityOwnable)par0).getOwner()) {
                return false;
            }
        } else if (par1 instanceof EntityPlayer && !par2 && ((EntityPlayer)par1).capabilities.disableDamage) {
            return false;
        }

        return !par3 || par0.getEntitySenses().canSee(par1);
    }

    protected boolean isSuitableTarget(EntityLivingBase par0, boolean par1) {
        if (!isSuitableTarget(this.taskOwner, par0, par1, this.shouldCheckSight)) {
            return false;
        }

        if (!this.taskOwner.isWithinHomeDistanceFromPosition(new BlockPos(par0))) {
            return false;
        }

        if (this.nearbyOnly) {
            if (--this.targetSearchDelay <= 0) {
                this.targetSearchStatus = 0;
            }

            if (this.targetSearchStatus == 0) {
                this.targetSearchStatus = this.canEasilyReach(par0) ? 1 : 2;
            }

            if (this.targetSearchStatus == 2) {
                return false;
            }
        }

        return true;
    }

    private boolean canEasilyReach(EntityLivingBase par0) {
        this.targetSearchDelay = 10 + this.taskOwner.getRNG().nextInt(5);
        PathEntity var2 = this.taskOwner.getNavigator().getPathToEntityLiving(par0);
        if (var2 == null) {
            return false;
        }

        PathPoint var3 = var2.getFinalPathPoint();
        if (var3 == null) {
            return false;
        }

        int var4 = var3.xCoord - MathHelper.floor_double(par0.posX);
        int var5 = var3.zCoord - MathHelper.floor_double(par0.posZ);
        return var4 * var4 + var5 * var5 <= 2.25;
    }
}
