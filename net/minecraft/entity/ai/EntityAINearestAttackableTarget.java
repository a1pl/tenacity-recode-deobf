package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntitySelectors;

public class EntityAINearestAttackableTarget<T extends EntityLivingBase> extends EntityAITarget {
    protected final Class<T> targetClass;
    private final int targetChance;
    protected final EntityAINearestAttackableTarget.Sorter theNearestAttackableTargetSorter;
    protected Predicate<? super T> targetEntitySelector;
    protected EntityLivingBase targetEntity;

    public EntityAINearestAttackableTarget(EntityCreature par0, Class<T> par1, boolean par2) {
        this(par0, par1, par2, false);
    }

    public EntityAINearestAttackableTarget(EntityCreature par0, Class<T> par1, boolean par2, boolean par3) {
        this(par0, par1, 10, par2, par3, (Predicate<? super T>)null);
    }

    public EntityAINearestAttackableTarget(
        EntityCreature par0, Class<T> par1, int par2, boolean par3, boolean par4, Predicate<? super T> par5
    ) {
        super(par0, par3, par4);
        this.targetClass = par1;
        this.targetChance = par2;
        this.theNearestAttackableTargetSorter = new EntityAINearestAttackableTarget.Sorter(par0);
        this.setMutexBits(1);
        this.targetEntitySelector = new Predicate<T>() {
            public boolean apply(T par0) {
                if (par5 != null && !par5.apply(par0)) {
                    return false;
                }

                if (par0 instanceof EntityPlayer) {
                    double var2 = EntityAINearestAttackableTarget.this.getTargetDistance();
                    if (par0.isSneaking()) {
                        var2 *= 0.8F;
                    }

                    if (par0.isInvisible()) {
                        float var4 = ((EntityPlayer)par0).getArmorVisibility();
                        if (var4 < 0.1F) {
                            var4 = 0.1F;
                        }

                        var2 *= 0.7F * var4;
                    }

                    if (par0.getDistanceToEntity(EntityAINearestAttackableTarget.this.taskOwner) > var2) {
                        return false;
                    }
                }

                return EntityAINearestAttackableTarget.this.isSuitableTarget(par0, false);
            }
        };
    }

    @Override
    public boolean shouldExecute() {
        if (this.targetChance > 0 && this.taskOwner.getRNG().nextInt(this.targetChance) != 0) {
            return false;
        }

        double var1 = this.getTargetDistance();
        List var3 = this.taskOwner
            .worldObj
            .getEntitiesWithinAABB(
                this.targetClass,
                this.taskOwner.getEntityBoundingBox().expand(var1, 4.0, var1),
                Predicates.and(this.targetEntitySelector, EntitySelectors.NOT_SPECTATING)
            );
        Collections.sort(var3, this.theNearestAttackableTargetSorter);
        if (var3.isEmpty()) {
            return false;
        }

        this.targetEntity = (EntityLivingBase)var3.get(0);
        return true;
    }

    @Override
    public void startExecuting() {
        this.taskOwner.setAttackTarget(this.targetEntity);
        super.startExecuting();
    }

    public static class Sorter implements Comparator<Entity> {
        private final Entity theEntity;

        public Sorter(Entity par0) {
            this.theEntity = par0;
        }

        public int compare(Entity par0, Entity par1) {
            double var3 = this.theEntity.getDistanceSqToEntity(par0);
            double var5 = this.theEntity.getDistanceSqToEntity(par1);
            return var3 < var5 ? -1 : (var3 > var5 ? 1 : 0);
        }
    }
}
