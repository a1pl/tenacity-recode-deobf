package dev.tenacity.event.impl.player;

import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;

public class LivingDeathEvent extends CancellableEvent {
    private final EntityLivingBase f196;
    private final DamageSource f197;

    public EntityLivingBase getEntity() {
        return this.f196;
    }

    public DamageSource getSource() {
        return this.f197;
    }

    public LivingDeathEvent(EntityLivingBase par0, DamageSource par1) {
        this.f196 = par0;
        this.f197 = par1;
    }
}
