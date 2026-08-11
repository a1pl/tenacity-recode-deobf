package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayerMP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityAIFindEntityNearest extends EntityAIBase {
    private static final Logger LOGGER = LogManager.getLogger();
    private EntityLiving mob;
    private final Predicate<EntityLivingBase> field_179443_c;
    private final EntityAINearestAttackableTarget.Sorter field_179440_d;
    private EntityLivingBase target;
    private Class<? extends EntityLivingBase> field_179439_f;

    public EntityAIFindEntityNearest(EntityLiving par0, Class<? extends EntityLivingBase> par1) {
        this.mob = par0;
        this.field_179439_f = par1;
        if (par0 instanceof EntityCreature) {
            LOGGER.warn("Use NearestAttackableTargetGoal.class for PathfinerMob mobs!");
        }

        this.field_179443_c = new Predicate<EntityLivingBase>() {
            public boolean apply(EntityLivingBase par0) {
                double var2 = EntityAIFindEntityNearest.this.getFollowRange();
                if (par0.isSneaking()) {
                    var2 *= 0.8F;
                }

                return par0.isInvisible()
                    ? false
                    : (
                        par0.getDistanceToEntity(EntityAIFindEntityNearest.this.mob) > var2
                            ? false
                            : EntityAITarget.isSuitableTarget(EntityAIFindEntityNearest.this.mob, par0, false, true)
                    );
            }
        };
        this.field_179440_d = new EntityAINearestAttackableTarget.Sorter(par0);
    }

    @Override
    public boolean shouldExecute() {
        double var1 = this.getFollowRange();
        List var3 = this.mob
            .worldObj
            .getEntitiesWithinAABB(
                this.field_179439_f, this.mob.getEntityBoundingBox().expand(var1, 4.0, var1), this.field_179443_c
            );
        Collections.sort(var3, this.field_179440_d);
        if (var3.isEmpty()) {
            return false;
        }

        this.target = (EntityLivingBase)var3.get(0);
        return true;
    }

    @Override
    public boolean continueExecuting() {
        EntityLivingBase var1 = this.mob.getAttackTarget();
        if (var1 == null) {
            return false;
        }

        if (!var1.isEntityAlive()) {
            return false;
        }

        double var2 = this.getFollowRange();
        return this.mob.getDistanceSqToEntity(var1) > var2 * var2
            ? false
            : !(var1 instanceof EntityPlayerMP) || !((EntityPlayerMP)var1).theItemInWorldManager.isCreative();
    }

    @Override
    public void startExecuting() {
        this.mob.setAttackTarget(this.target);
        super.startExecuting();
    }

    @Override
    public void resetTask() {
        this.mob.setAttackTarget((EntityLivingBase)null);
        super.startExecuting();
    }

    protected double getFollowRange() {
        IAttributeInstance var1 = this.mob.getEntityAttribute(SharedMonsterAttributes.followRange);
        return var1 == null ? 16.0 : var1.getAttributeValue();
    }
}
