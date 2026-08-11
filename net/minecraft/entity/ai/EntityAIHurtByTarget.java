package net.minecraft.entity.ai;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;

public class EntityAIHurtByTarget extends EntityAITarget {
    private boolean entityCallsForHelp;
    private int revengeTimerOld;
    private final Class[] targetClasses;

    public EntityAIHurtByTarget(EntityCreature par0, boolean par1, Class... par2) {
        super(par0, false);
        this.entityCallsForHelp = par1;
        this.targetClasses = par2;
        this.setMutexBits(1);
    }

    @Override
    public boolean shouldExecute() {
        int var1 = this.taskOwner.getRevengeTimer();
        return var1 != this.revengeTimerOld && this.isSuitableTarget(this.taskOwner.getAITarget(), false);
    }

    @Override
    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.taskOwner.getAITarget());
        this.revengeTimerOld = this.taskOwner.getRevengeTimer();
        if (this.entityCallsForHelp) {
            double var1 = this.getTargetDistance();

            for (EntityCreature var4 : this.taskOwner
                .worldObj
                .getEntitiesWithinAABB(
                    this.taskOwner.getClass(),
                    new AxisAlignedBB(
                            this.taskOwner.posX,
                            this.taskOwner.posY,
                            this.taskOwner.posZ,
                            this.taskOwner.posX + 1.0,
                            this.taskOwner.posY + 1.0,
                            this.taskOwner.posZ + 1.0
                        )
                        .expand(var1, 10.0, var1)
                )) {
                if (this.taskOwner != var4
                    && var4.getAttackTarget() == null
                    && !var4.isOnSameTeam(this.taskOwner.getAITarget())) {
                    boolean var5 = false;

                    for (Class var9 : this.targetClasses) {
                        if (var4.getClass() == var9) {
                            var5 = true;
                            break;
                        }
                    }

                    if (!var5) {
                        this.setEntityAttackTarget(var4, this.taskOwner.getAITarget());
                    }
                }
            }
        }

        super.startExecuting();
    }

    protected void setEntityAttackTarget(EntityCreature par0, EntityLivingBase par1) {
        par0.setAttackTarget(par1);
    }
}
