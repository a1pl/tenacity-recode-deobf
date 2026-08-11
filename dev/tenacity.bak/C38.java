package dev.tenacity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;

public class C38 extends C121 {
    private final EntityLivingBase f196;
    private final DamageSource f197;

    public EntityLivingBase getEntity() {
        return this.f196;
    }

    public DamageSource getSource() {
        return this.f197;
    }

    public C38(EntityLivingBase par0, DamageSource par1) {
        this.f196 = par0;
        this.f197 = par1;
    }
}
