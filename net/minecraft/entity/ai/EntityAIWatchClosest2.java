package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;

public class EntityAIWatchClosest2 extends EntityAIWatchClosest {
    public EntityAIWatchClosest2(EntityLiving par0, Class<? extends Entity> par1, float par2, float par3) {
        super(par0, par1, par2, par3);
        this.setMutexBits(3);
    }
}
