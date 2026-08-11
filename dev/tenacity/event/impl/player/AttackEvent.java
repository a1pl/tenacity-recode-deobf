package dev.tenacity.event.impl.player;


import dev.tenacity.event.impl.CancellableEvent;
import net.minecraft.entity.EntityLivingBase;

public class AttackEvent extends CancellableEvent {
    private final EntityLivingBase f1768;

    public EntityLivingBase getTargetEntity() {
        return this.f1768;
    }

    public AttackEvent(EntityLivingBase par0) {
        this.f1768 = par0;
    }
}
