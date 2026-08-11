package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAITargetNonTamed<T extends EntityLivingBase> extends EntityAINearestAttackableTarget {
    private EntityTameable theTameable;

    public EntityAITargetNonTamed(EntityTameable par0, Class<T> par1, boolean par2, Predicate<? super T> par3) {
        super(par0, par1, 10, par2, false, par3);
        this.theTameable = par0;
    }

    @Override
    public boolean shouldExecute() {
        return !this.theTameable.isTamed() && super.shouldExecute();
    }
}
